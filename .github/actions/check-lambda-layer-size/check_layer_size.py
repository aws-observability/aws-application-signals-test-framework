#!/usr/bin/env python3
# Copyright Amazon.com, Inc. or its affiliates. All Rights Reserved.
# SPDX-License-Identifier: Apache-2.0
"""Compare a newly built Lambda layer zip against a baseline layer zip.

Reports the compressed (zip) size, the uncompressed size, and the top-level
packages that grew the most. Exits with status 1 when the uncompressed size grew
by more than the given threshold, so the calling workflow can flag the commit.
The uncompressed size is what Lambda extracts and loads at cold start, and what
the 250 MB unzipped limit applies to; the zip size is reported for reference.
"""

import argparse
import os
import sys
import zipfile
from collections import defaultdict


def group_key(name: str, depth: int) -> str:
    parts = name.split("/")
    key = parts[:depth]
    # Scoped npm packages (@scope/name) live one level deeper.
    if len(parts) > depth and key and key[-1].startswith("@"):
        key = parts[: depth + 1]
    return "/".join(key)


def read_layer(path: str, depth: int):
    groups = defaultdict(int)
    uncompressed = 0
    with zipfile.ZipFile(path) as zf:
        for info in zf.infolist():
            if info.is_dir():
                continue
            uncompressed += info.file_size
            groups[group_key(info.filename, depth)] += info.file_size
    return os.path.getsize(path), uncompressed, groups


def mb(num_bytes: int) -> str:
    return f"{num_bytes / (1024 * 1024):.2f} MB"


def pct(new: int, old: int) -> float:
    return 0.0 if old == 0 else (new - old) * 100.0 / old


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--new", required=True, help="Path to the newly built layer zip")
    parser.add_argument("--baseline", required=True, help="Path to the baseline layer zip")
    parser.add_argument("--baseline-label", default="baseline", help="Label for the baseline, e.g. a release tag")
    parser.add_argument("--threshold", type=float, default=10.0, help="Max allowed growth of the unzipped size, in percent")
    parser.add_argument("--group-depth", type=int, default=2, help="Path depth used to group files into packages")
    parser.add_argument("--top", type=int, default=10, help="Number of largest package changes to list")
    args = parser.parse_args()

    new_zip, new_raw, new_groups = read_layer(args.new, args.group_depth)
    old_zip, old_raw, old_groups = read_layer(args.baseline, args.group_depth)

    zip_pct = pct(new_zip, old_zip)
    raw_pct = pct(new_raw, old_raw)
    regressed = raw_pct > args.threshold

    lines = [
        "## Lambda layer size check",
        "",
        f"Baseline: `{args.baseline_label}`. Threshold: +{args.threshold:g}% unzipped size.",
        "",
        "| | Baseline | New | Change |",
        "|---|---|---|---|",
        f"| Zip size | {mb(old_zip)} | {mb(new_zip)} | {zip_pct:+.2f}% |",
        f"| Unzipped size | {mb(old_raw)} | {mb(new_raw)} | {raw_pct:+.2f}% |",
        "",
    ]

    deltas = []
    for key in set(new_groups) | set(old_groups):
        delta = new_groups.get(key, 0) - old_groups.get(key, 0)
        if delta:
            deltas.append((key, old_groups.get(key, 0), new_groups.get(key, 0), delta))
    deltas.sort(key=lambda d: abs(d[3]), reverse=True)
    if deltas:
        lines += [
            f"Largest unzipped size changes by package (top {args.top}):",
            "",
            "| Package | Baseline | New | Change |",
            "|---|---|---|---|",
        ]
        for key, old, new, delta in deltas[: args.top]:
            status = " (added)" if old == 0 else " (removed)" if new == 0 else ""
            lines.append(f"| `{key}`{status} | {mb(old)} | {mb(new)} | {delta / 1024:+.1f} KB |")
        lines.append("")

    report = "\n".join(lines)
    print(report)
    summary = os.environ.get("GITHUB_STEP_SUMMARY")
    if summary:
        with open(summary, "a", encoding="utf-8") as f:
            f.write(report + "\n")

    if regressed:
        print(
            f"::warning title=Lambda layer size regression::Unzipped layer size grew {raw_pct:+.2f}% "
            f"vs {args.baseline_label}, above the +{args.threshold:g}% threshold (zip {zip_pct:+.2f}%)."
        )
        return 1
    return 0


if __name__ == "__main__":
    sys.exit(main())

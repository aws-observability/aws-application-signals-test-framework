#!/bin/bash
## Copyright Amazon.com, Inc. or its affiliates. All Rights Reserved.
## SPDX-License-Identifier: Apache-2.0

# Appends the Lambda layer zip size and unzipped size to a perf test result file,
# in the same "key": "value" format as the init duration results, so both are
# recorded together.
#
# Usage: layer-size.sh <layer zip> <result file>
set -euo pipefail

LAYER_ZIP=$1
RESULT_FILE=$2

if [ ! -f "$LAYER_ZIP" ]; then
  echo "::error::Layer zip not found: $LAYER_ZIP"
  exit 1
fi

python3 -I - "$LAYER_ZIP" "$RESULT_FILE" <<'EOF'
import os, sys, zipfile

layer_zip, result_file = sys.argv[1], sys.argv[2]
with zipfile.ZipFile(layer_zip) as zf:
    unzipped = sum(i.file_size for i in zf.infolist() if not i.is_dir())
sizes = (
    f'"Layer_Zip_Size_MB": "{os.path.getsize(layer_zip) / 1048576:.2f}",\n'
    f'"Layer_Unzipped_Size_MB": "{unzipped / 1048576:.2f}"'
)

existing = ""
if os.path.exists(result_file):
    with open(result_file, encoding="utf-8") as f:
        existing = f.read().rstrip()
with open(result_file, "w", encoding="utf-8") as f:
    f.write((existing + ",\n" if existing else "") + sizes + "\n")

print(f"Layer size appended to {result_file}:\n{sizes}")
summary = os.environ.get("GITHUB_STEP_SUMMARY")
if summary:
    with open(summary, "a", encoding="utf-8") as f:
        f.write(f"### Lambda layer size\n```\n{sizes}\n```\n")
EOF

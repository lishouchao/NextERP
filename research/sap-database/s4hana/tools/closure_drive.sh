#!/bin/bash
# Iterate FK-closure fetch until convergence for a module domain.
# Usage: closure_drive.sh <module-dir> <module-name> <prefixes-comma-separated> <max-rounds>
DIR="$1"; MOD="$2"; PREFIXES="$3"; MAXR="${4:-8}"
BASE="/home/lishouchao/VSCode/NextERP/research/sap-database/s4hana"
for round in $(seq 2 "$MAXR"); do
  LIST="/tmp/sap-tools/closure_round${round}.txt"
  python3 -I - "$BASE" "$PREFIXES" "$LIST" <<'EOF'
import sys, re, glob, os
base, prefixes, out = sys.argv[1], sys.argv[2].split(','), sys.argv[3]
have = {os.path.basename(f)[:-3] for f in glob.glob(os.path.join(base, '*/tables/*.md'))}
refs = set()
for f in glob.glob(os.path.join(base, '*/tables/*.md')):
    for m in re.finditer(r'^\| `([A-Z0-9_/]+)` \|', open(f).read(), re.M):
        refs.add(m.group(1))
missing = sorted(t for t in refs if t not in have and t.startswith(tuple(prefixes))
                 and len(t) >= 4 and '/' not in t)
open(out, 'w').write('\n'.join(missing))
print(f'round candidates: {len(missing)}')
EOF
  N=$(grep -c . "$LIST" 2>/dev/null || echo 0)
  if [ "$N" -eq 0 ]; then echo "CONVERGED at round $((round-1))"; break; fi
  echo "=== round $round: $N tables ==="
  /tmp/sap-tools/batch_fetch.sh "$LIST" "$DIR" "$MOD"
done
echo "DRIVER DONE"

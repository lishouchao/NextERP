#!/bin/bash
# Batch fetch SAP table structures: batch_fetch.sh <tables-file> <module-dir> <module-name>
TABLES_FILE="$1"; DIR="$2"; MOD="$3"
BASE="/home/lishouchao/VSCode/NextERP/research/sap-database/s4hana"
mkdir -p "$BASE/$DIR"
ok=0; fail=0; failed_list=""
while read -r t; do
  [ -z "$t" ] && continue
  [ -s "$BASE/$DIR/$t.md" ] && continue
  if [ ! -s "/tmp/sap-tables-cache/$t.html" ]; then
    curl -s --max-time 25 "https://datapanda.eu/en/sap/table/$t" \
      -H "User-Agent: Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36" \
      -o "/tmp/sap-tables-cache/$t.html" || true
    sleep 0.6
  fi
  if python3 -I /tmp/sap-tools/gen_table_md.py "/tmp/sap-tables-cache/$t.html" "$BASE/$DIR/$t.md" --module "$MOD" >/dev/null 2>&1; then
    ok=$((ok+1))
  else
    fail=$((fail+1)); failed_list="$failed_list $t"
    rm -f "$BASE/$DIR/$t.md"
  fi
done < "$TABLES_FILE"
echo "DONE ok=$ok fail=$fail failed:$failed_list"

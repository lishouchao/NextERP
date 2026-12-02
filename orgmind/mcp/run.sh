#!/usr/bin/env bash
# OrgMind MCP Server 启动脚本(Claude Code / 其他 MCP 客户端经 stdio 接入)
# 可用环境变量:ORGMIND_URL(默认 http://localhost:8090)、ORGMIND_ONTOLOGY(默认 ../ontology/ontology.json)
set -euo pipefail
cd "$(dirname "$0")"
exec mvn -q -B exec:java

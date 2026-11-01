#!/bin/sh
# Control Manager (Linux). Heap: sửa -Xmx nếu chạy nhiều slot (Cài đặt → Heap và JVM…).
cd "$(dirname "$0")" || exit 1
if ! command -v java >/dev/null 2>&1; then
  echo "Không tìm thấy Java. Cài Java 17 trở lên (ví dụ Temurin: https://adoptium.net) rồi chạy lại."
  exit 1
fi
exec java -Xmx2g -jar manager.jar game.jar

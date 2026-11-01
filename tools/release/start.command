#!/bin/sh
# Control Manager (macOS): nhấp đúp để chạy. Heap: sửa -Xmx nếu chạy nhiều slot (Cài đặt → Heap và JVM…).
cd "$(dirname "$0")" || exit 1
if ! /usr/libexec/java_home >/dev/null 2>&1; then # /usr/bin/java is a stub even without a JDK
  echo "Không tìm thấy Java. Cài Java 17 trở lên (ví dụ Temurin: https://adoptium.net) rồi chạy lại."
  read -r _
  exit 1
fi
exec java -Xmx2g -jar manager.jar game.jar

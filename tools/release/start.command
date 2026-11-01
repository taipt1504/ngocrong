#!/bin/sh
# Control Manager (macOS): nhấp đúp để chạy. Heap: sửa -Xmx nếu chạy nhiều slot (Cài đặt → Heap và JVM…).
cd "$(dirname "$0")" || exit 1
if ! java -version >/dev/null 2>&1; then # /usr/bin/java is a stub that fails without a JDK; java_home misses SDKMAN/Homebrew ones
  echo "Không tìm thấy Java. Cài Java 21 trở lên (ví dụ Temurin: https://adoptium.net) rồi chạy lại."
  read -r _
  exit 1
fi
exec java -Xmx2g -jar manager.jar game.jar

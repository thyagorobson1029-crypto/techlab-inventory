#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
mkdir -p lib build
base=https://repo.maven.apache.org/maven2
fetch() { if [ ! -f "lib/$1" ]; then curl -fsSL "$base/$2" -o "lib/$1.tmp" && mv "lib/$1.tmp" "lib/$1"; fi; }
fetch sqlite-jdbc.jar org/xerial/sqlite-jdbc/3.46.1.0/sqlite-jdbc-3.46.1.0.jar
fetch slf4j-api.jar org/slf4j/slf4j-api/2.0.16/slf4j-api-2.0.16.jar
fetch slf4j-nop.jar org/slf4j/slf4j-nop/2.0.16/slf4j-nop-2.0.16.jar
find src -name '*.java' -print0 | xargs -0 javac -encoding UTF-8 -d build
exec java -cp 'build:lib/*' Techlab.Main "$@"

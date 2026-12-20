#!/usr/bin/env bash
set -e
mkdir -p out
if [ "$1" = "--check" ]; then
  javac -encoding UTF-8 -d out src/main/java/edu/vsu/uis/*.java src/test/java/edu/vsu/uis/DomainChecks.java
  java -Dfile.encoding=UTF-8 -cp out edu.vsu.uis.DomainChecks
elif [ "$1" = "--demo" ]; then
  javac -encoding UTF-8 -d out src/main/java/edu/vsu/uis/*.java
  java -Dfile.encoding=UTF-8 -cp out edu.vsu.uis.Main --demo
else
  javac -encoding UTF-8 -d out src/main/java/edu/vsu/uis/*.java
  java -Dfile.encoding=UTF-8 -cp out edu.vsu.uis.Main
fi

#!/bin/sh
# Compiles src/ and test/ into out/ and runs all tests with the JUnit console launcher.
# Arguments are passed to the test JVM, e.g. ./run-tests.sh -Dbridge=Real
set -e
cd "$(dirname "$0")"

JAR=lib/junit-platform-console-standalone-1.14.5.jar

rm -rf out
mkdir -p out
find src test -name '*.java' | sed 's/.*/"&"/' > out/sources.txt
javac -encoding UTF-8 --release 11 -d out -cp "$JAR" @out/sources.txt

exec java "$@" -jar "$JAR" execute --class-path out --scan-class-path --disable-ansi-colors

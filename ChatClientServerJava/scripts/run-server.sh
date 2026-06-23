#!/usr/bin/env bash
cd "$(dirname "$0")/.."
mkdir -p out
javac -d out src/server/*.java src/client/*.java
java -cp out server.ChatServer

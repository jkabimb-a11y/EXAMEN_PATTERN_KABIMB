@echo off
cd /d %~dp0\..
if not exist out mkdir out
javac -d out src\server\*.java src\client\*.java
java -cp out server.ChatServer
pause

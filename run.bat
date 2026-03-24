@ECHO OFF
cd src
javac *.java -d bin
java -cp bin Othello human Ultron
cd ..

RUNNING TESTS

1) Open terminal in this project folder.

2) Compile

macOS / Linux:
javac -cp .:lib/junit-platform-console-standalone-1.13.0-M3.jar Deck.java Player.java PackReader.java GameDriver.java DeckTest.java PlayerTest.java PackReaderTest.java GameDriverTest.java TestSuite.java

Windows:
javac -cp ".;lib\junit-platform-console-standalone-1.13.0-M3.jar" *.java

3) Run (all OS):

Full Suite:
java -jar lib/junit-platform-console-standalone-1.13.0-M3.jar --class-path . --select-class TestSuite

Deck:
java -jar lib/junit-platform-console-standalone-1.13.0-M3.jar --class-path . --select-class DeckTest

Player:
java -jar lib/junit-platform-console-standalone-1.13.0-M3.jar --class-path . --select-class PlayerTest

PackReader:
java -jar lib/junit-platform-console-standalone-1.13.0-M3.jar --class-path . --select-class PackReaderTest

GameDriver:
java -jar lib/junit-platform-console-standalone-1.13.0-M3.jar --class-path . --select-class GameDriverTest

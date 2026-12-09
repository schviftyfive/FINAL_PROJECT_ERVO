Dungeon Dash

By Liz Olin

Dungeon Dash is a 2D maze game written in Java with Swing. Find the key, reach the exit, and don't get caught by the monster. Each coin you pick up adds to your score, but it also makes the monster faster.

How to Run
Open the project in Eclipse.
Make sure level1.txt is in the project's root folder.
Run DungeonDash.java.
Controls
Key	Action
W A S D or arrow keys	Move
P	Pause / resume
R	Restart after the game ends
Level File

The map is read from level1.txt. Each character is one square:

Symbol	Meaning
|	Wall
.	Floor
*	Player
M	Monster
$	Coin
K	Key
^	Exit

Every row must be the same length.

Classes
DungeonDash: application class with main()
GamePanel: game loop, keyboard input and drawing
GameMap: loads and draws the level
Entity: abstract parent of everything on the map
Player and Monster: extend Entity
Item: abstract parent of things you can pick up
Coin and Key: extend Item
Inventory<T extends Item>: generic array-based list of collected items
Scoring

10 points per coin, plus a time bonus of up to 500 points for escaping quickly.

Sources / Inspiration
Java Swing documentation (Oracle)
Add any other sources or inspiration here.

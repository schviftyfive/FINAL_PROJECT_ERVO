import java.awt.Color;
import java.awt.Graphics;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

//Each of the characters mean a different 'drawn' part of the map. (|=wall, . = floor, ^ = exit, etc)
public class GameMap {

    public static final char WALL = '|';
    public static final char FLOOR = '.';
    public static final char EXIT = '^';
    public static final char PLAYER = '*';
    public static final char MONSTER = 'M';
    public static final char COIN = '$';
    public static final char KEY = 'K';

    
    private final char[][] layout;
    private final int rows;
    private final int cols;

    private GameMap(char[][] layout) {
        this.layout = layout;
        
        rows = layout.length;
        cols = layout[0].length;
    }

    public static GameMap load(String fileName) throws FileNotFoundException {
        
        ArrayList<String> lines = new ArrayList<String>();
        Scanner in = new Scanner(new File(fileName));
        while (in.hasNextLine()) {
            String line = in.nextLine().trim();
            
            if (line.length() > 0) {
                lines.add(line);
            }
        }
        in.close();

        if (lines.isEmpty()) {
            throw new IllegalArgumentException(fileName + " is empty.");
        }

        int width = lines.get(0).length();
        char[][] layout = new char[lines.size()][];
        
        int players = 0, monsters = 0, exits = 0, keys = 0;

        for (int r = 0; r < lines.size(); r++) {
            String line = lines.get(r);
            int lineNum = r + 1;
            if (line.length() != width) {
                throw new IllegalArgumentException("Line " + lineNum + " is " + line.length()
                        + " characters long, but line 1 is " + width + ".");
            }
            layout[r] = line.toCharArray();
            
   
        }
        return new GameMap(layout);
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    
    public char getStartChar(int row, int col) {
        return layout[row][col];
    }

    public boolean inBounds(int row, int col) {
        return row >= 0 && row < rows && col >= 0 && col < cols;
    }

    public boolean isWall(int row, int col) {
        return !inBounds(row, col) || layout[row][col] == WALL;
    }

    public boolean isExit(int row, int col) {
        return inBounds(row, col) && layout[row][col] == EXIT;
    }
    
    //Here is where I drew the walls and exit
    public void drawTiles(Graphics g, int size, int top, boolean exitUnlocked) {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int x = c * size;
                int y = top + r * size;
                
                if (isWall(r, c)) {
                    g.setColor(new Color(45, 45, 60));
                    g.fillRect(x, y, size, size);
                } else {
                    g.setColor(new Color(225, 220, 205));
                    g.fillRect(x, y, size, size);
                }
                
                if (isExit(r, c)) {
                    
                    g.setColor(exitUnlocked ? new Color(46, 160, 67) : new Color(110, 110, 110));
                    g.fillRect(x + 5, y + 3, size - 10, size - 3);
                    if (!exitUnlocked) {
                        g.setColor(new Color(245, 197, 24));
                        g.drawArc(x + size / 2 - 5, y + 8, 10, 12, 0, 180);
                        g.fillRect(x + size / 2 - 7, y + 14, 14, 10);
                    }
                }
            }
        }
    }
}

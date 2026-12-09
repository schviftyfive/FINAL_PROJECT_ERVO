import java.awt.Color;
import java.awt.Graphics;
import java.util.Random;

public class Monster extends Entity {

    private static final int START_DELAY = 8; // 8=0.4 seconds/step
    private static final int MIN_DELAY = 3;
    private static final int[][] STEPS = { {-1, 0}, {1, 0}, {0, -1}, {0, 1} };
    
    private int moveDelay = START_DELAY;
    private int tickCount;
    private final Random rng = new Random();

    public Monster(int row, int col) {
        super(row, col);
    }

    @Override
    public void update(GamePanel game) {
        tickCount++;
        
        if (tickCount < moveDelay) {
            return;
        }
        tickCount = 0;

        
        int[][] distance = stepsFromPlayer(game);


        int best = Integer.MAX_VALUE;
        int[] bestRows = new int[4];
        int[] bestCols = new int[4];
        int bestCount = 0;
        
        for (int[] step : STEPS) {
            int r = getRow() + step[0];
            int c = getCol() + step[1];
            if (game.getMap().isWall(r, c) || distance[r][c] < 0) {
                continue;
            }
            if (distance[r][c] < best) {
                best = distance[r][c];
                bestCount = 0;
            }
            if (distance[r][c] == best) {
                bestRows[bestCount] = r;
                bestCols[bestCount] = c;
                bestCount++;
            }
        }
        if (bestCount > 0) {
            int pick = rng.nextInt(bestCount);
            moveTo(bestRows[pick], bestCols[pick]);
        }
    }
    
    
    private int[][] stepsFromPlayer(GamePanel game) {
        GameMap map = game.getMap();
        int[][] distance = new int[map.getRows()][map.getCols()];
        for (int r = 0; r < map.getRows(); r++) {
            for (int c = 0; c < map.getCols(); c++) {
                distance[r][c] = -1;
            }
        }

      
        int[] queueRows = new int[map.getRows() * map.getCols()];
        int[] queueCols = new int[map.getRows() * map.getCols()];
        int front = 0;
        int back = 0;

        Player player = game.getPlayer();
        distance[player.getRow()][player.getCol()] = 0;
        queueRows[back] = player.getRow();
        queueCols[back] = player.getCol();
        back++;

        while (front < back) {
            int r = queueRows[front];
            int c = queueCols[front];
            front++;
            for (int[] step : STEPS) {
                int nr = r + step[0];
                int nc = c + step[1];
                if (!map.isWall(nr, nc) && distance[nr][nc] == -1) {
                    distance[nr][nc] = distance[r][c] + 1;
                    queueRows[back] = nr;
                    queueCols[back] = nc;
                    back++;
                }
            }
        }
        return distance;
    }
    
    public void speedUp() {
    	
        if (moveDelay > MIN_DELAY) {
            moveDelay--;
        }
    }

    public double getSpeed() {
        return 1000.0 / (moveDelay * GamePanel.TICK_MS);
    }

    // I had to completely 'draw' every element in the game with fill and set colors
    @Override
    public void draw(Graphics g, int x, int y, int size) {
        g.setColor(new Color(220, 50, 47));
        g.fillRect(x + 4, y + 4, size - 8, size - 8);
        g.setColor(Color.WHITE); // two eyes
        g.fillRect(x + size / 3 - 3, y + size / 3, 5, 5);
        g.fillRect(x + 2 * size / 3 - 2, y + size / 3, 5, 5);
    }
}

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.FileNotFoundException;
import javax.swing.JPanel;
import javax.swing.Timer;
//This class is where I bring the game to 'life' (GUI)
public class GamePanel extends JPanel implements KeyListener, ActionListener {

    private static final long serialVersionUID = 1L;

    public static final int TILE = 32;           
    public static final int TICK_MS = 50;        
    private static final int BAR = 44;           
    private static final int MESSAGE_TICKS = 40;

    private final GameMap map;
    private final Timer timer;

    private Player player;
    private Monster monster;
    private Entity[] entities;
    private int entityCount;
    private int ticks;
    
    private boolean paused;
    private boolean gameOver;
    private boolean won;
    private String message = "";
    private int messageTicks;

    public GamePanel(String levelFile) throws FileNotFoundException {
        map = GameMap.load(levelFile);
    
        setPreferredSize(new Dimension(map.getCols() * TILE, BAR + map.getRows() * TILE));
        setFocusable(true);
        addKeyListener(this);
        
        timer = new Timer(TICK_MS, this);
        
        restart();
    }

    public void start() {
        timer.start();
        
        requestFocusInWindow();
    }

    public GameMap getMap() {
        return map;
    }

    public Player getPlayer() {
        return player;
    }
    //this is where you start the actual game (or restart)
    private void restart() {
        entities = new Entity[map.getRows() * map.getCols()];
        entityCount = 0;
        for (int r = 0; r < map.getRows(); r++) {
            
        	for (int c = 0; c < map.getCols(); c++) {
                
            	char ch = map.getStartChar(r, c);
                
            	if (ch == GameMap.COIN) {
                    addEntity(new Coin(r, c));
                
            	} else if (ch == GameMap.KEY) {
                    addEntity(new Key(r, c));
                
            	} else if (ch == GameMap.PLAYER) {
                    player = new Player(r, c);
                
            	} else if (ch == GameMap.MONSTER) {
                    monster = new Monster(r, c);
                }
            }
        }
        
        addEntity(player);
        addEntity(monster);

        ticks = 0;
        paused = false;
        gameOver = false;
        won = false;
        
        showMessage("Get the key, then reach the exit!");
        repaint();
    }

    private void addEntity(Entity e) {
        entities[entityCount] = e;
        entityCount++;
    }

    private void removeEntity(int index) {
        for (int i = index; i < entityCount - 1; i++) {
            entities[i] = entities[i + 1];
        }
        
        entityCount--;
        entities[entityCount] = null;
    }

    private void showMessage(String text) {
        message = text;
        messageTicks = MESSAGE_TICKS;
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (paused || gameOver) {
            return;
        }
        ticks++;
        for (int i = 0; i < entityCount; i++) {
            entities[i].update(this); 
        }
        
        checkPickup();
        checkEnd();
        
        if (messageTicks > 0) {
            messageTicks--;
        }
        repaint();
    }

    private void checkPickup() {
        for (int i = entityCount - 1; i >= 0; i--) {
            Entity e = entities[i];
            
            if (e != player && e.isAt(player)) {
                String text = e.touchedBy(player);
            
                if (text != null) {
                    removeEntity(i);
                    showMessage(text);
                
                    if (e instanceof Coin) {
                        monster.speedUp();
                    }
                }
            
            }
        }
        
        
    }

    private void checkEnd() {
        if (monster.isAt(player)) {
            
        	gameOver = true;
            won = false;
        
        } else if (map.isExit(player.getRow(), player.getCol())) {
        
        	if (player.getInventory().has(Key.class)) {
                gameOver = true;
                won = true;
            
        	} else if (messageTicks == 0) {
                showMessage("The exit is locked. Find the key!");
            }
        }
    }

    private double getSeconds() {
        return (ticks * TICK_MS / 1000.0);
    }
    
    private int getScore() {
        int coins = player.getInventory().countOf(Coin.class);
        int timeBonus = Math.max(0, 500 - (int) getSeconds() * 5);
        
        return coins * Coin.VALUE + timeBonus;
    }

    //Key press events (works with WASD and arrow keys)
    @Override
    public void keyPressed(KeyEvent e) {
        
    	int key = e.getKeyCode();
        
    	if (key == KeyEvent.VK_W || key == KeyEvent.VK_UP) {
            player.setDirection(-1, 0);
        
    	} else if (key == KeyEvent.VK_S || key == KeyEvent.VK_DOWN) {
            player.setDirection(1, 0);
        
    	} else if (key == KeyEvent.VK_A || key == KeyEvent.VK_LEFT) {
            player.setDirection(0, -1);
        
    	} else if (key == KeyEvent.VK_D || key == KeyEvent.VK_RIGHT) {
            player.setDirection(0, 1);
        
    	} else if (key == KeyEvent.VK_P && !gameOver) {
            paused = !paused;
            repaint();
        
    	} else if (key == KeyEvent.VK_R && gameOver) {
            restart();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        
        if (key == KeyEvent.VK_W || key == KeyEvent.VK_UP || key == KeyEvent.VK_S || key == KeyEvent.VK_DOWN
                || key == KeyEvent.VK_A || key == KeyEvent.VK_LEFT || key == KeyEvent.VK_D || key == KeyEvent.VK_RIGHT) {
            player.stop();
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        boolean hasKey = player.getInventory().has(Key.class);
        
        map.drawTiles(g, TILE, BAR, hasKey);
        
        for (int i = 0; i < entityCount; i++) {
            Entity e = entities[i];
            e.draw(g, e.getCol() * TILE, BAR + e.getRow() * TILE, TILE);
        }
        drawTopBar(g, hasKey);
        
        if (paused) {
            drawOverlay(g, "Paused", "Press P to keep playing");
        
        } else if (gameOver && won) {
            drawOverlay(g, "You escaped!", "Score: " + getScore() + "   Press R to play again");
        
        } else if (gameOver) {
            drawOverlay(g, "Caught by the monster!", "Press R to try again");
        
        }
    
    }
    

    private void drawTopBar(Graphics g, boolean hasKey) {
        
    	g.setColor(new Color(30, 30, 40));
        g.fillRect(0, 0, getWidth(), BAR);
        g.setColor(Color.WHITE);
        g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        
        String status = String.format("Time: %.1fs   Coins: %d   Key: %s   Monster: %.1f steps/s",
                getSeconds(), player.getInventory().countOf(Coin.class), hasKey ? "yes" : "no", monster.getSpeed());
        
        g.drawString(status, 10, 18);
        
        if (messageTicks > 0) {
            g.setColor(new Color(245, 197, 24));
            g.drawString(message, 10, 36);
        }
        
    }

    private void drawOverlay(Graphics g, String title, String subtitle) {
        
    	g.setColor(new Color(0, 0, 0, 170));
        g.fillRect(0, BAR, getWidth(), getHeight() - BAR);
        g.setColor(Color.WHITE);
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 28));
        
        int w = g.getFontMetrics().stringWidth(title);
        
        g.drawString(title, (getWidth() - w) / 2, getHeight() / 2);
        g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 15));
        
        w = g.getFontMetrics().stringWidth(subtitle);
        
        g.drawString(subtitle, (getWidth() - w) / 2, getHeight() / 2 + 28);
    }
    
}

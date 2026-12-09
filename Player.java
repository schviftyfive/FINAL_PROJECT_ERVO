import java.awt.Color;
import java.awt.Graphics;

/**
 * The player. Pressing a key moves one square; holding it keeps moving
 * one square every MOVE_TICKS ticks.
 */
public class Player extends Entity {

    /** Ticks between steps while a key is held (3 ticks = 0.15 seconds). */
    private static final int MOVE_TICKS = 3;

    private final Inventory<Item> inventory = new Inventory<Item>();

    private int dRow;              // direction of the key being pressed
    private int dCol;
    private boolean keyHeld;       // is a movement key down right now?
    private boolean stepWaiting;   // a press that hasn't moved us yet (so a quick tap still counts)
    private int cooldown;          // ticks until we may step again

    public Player(int row, int col) {
        super(row, col);
    }

    public Inventory<Item> getInventory() {
        return inventory;
    }

    /** Called when a movement key is pressed. */
    public void setDirection(int dRow, int dCol) {
        if (!keyHeld || dRow != this.dRow || dCol != this.dCol) {
            stepWaiting = true; // a new press, not the keyboard's auto-repeat
        }
        this.dRow = dRow;
        this.dCol = dCol;
        keyHeld = true;
    }

    /** Called when a movement key is released. */
    public void stop() {
        keyHeld = false;
    }

    @Override
    public void update(GamePanel game) {
        if (cooldown > 0) {
            cooldown--;
        }
        if ((keyHeld || stepWaiting) && cooldown == 0) {
            int r = getRow() + dRow;
            int c = getCol() + dCol;
            if (!game.getMap().isWall(r, c)) {
                moveTo(r, c);
            }
            stepWaiting = false;
            cooldown = MOVE_TICKS;
        }
    }

    @Override
    public void draw(Graphics g, int x, int y, int size) {
        g.setColor(new Color(52, 120, 246));
        g.fillOval(x + 4, y + 4, size - 8, size - 8);
    }
}

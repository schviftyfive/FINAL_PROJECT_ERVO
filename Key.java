import java.awt.Color;
import java.awt.Graphics;

public class Key extends Item {

    public Key(int row, int col) {
        super("Key", row, col);
    }

    @Override
    public String onPickup(Player player) {
        player.getInventory().add(this);
        return "Picked up the key - the exit is unlocked!";
    }

    //Yet again, I had to 'draw' the key instead of pulling from a png file
    @Override
    public void draw(Graphics g, int x, int y, int size) {
        g.setColor(new Color(212, 160, 23));
        int mid = y + size / 2;
        g.fillOval(x + 5, mid - 6, 12, 12);              
        g.fillRect(x + 15, mid - 2, size - 21, 4);       
        g.fillRect(x + size - 10, mid, 3, 6);            
        g.fillRect(x + size - 15, mid, 3, 5);
    }
}

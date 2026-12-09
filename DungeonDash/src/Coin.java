import java.awt.Color;
import java.awt.Graphics;

public class Coin extends Item {

    public static final int VALUE = 10;

    public Coin(int row, int col) {
        super("Coin", row, col);
    }

    @Override
    public String onPickup(Player player) {
        player.getInventory().add(this);
        return "Picked up a coin (+" + VALUE + ")";
    }

    //'Drawing' the coins shape and color
    @Override
    public void draw(Graphics g, int x, int y, int size) {
        g.setColor(new Color(245, 197, 24));
        g.fillOval(x + size / 4, y + size / 4, size / 2, size / 2);
        g.setColor(new Color(180, 130, 0));
        g.drawOval(x + size / 4, y + size / 4, size / 2, size / 2);
    }
}

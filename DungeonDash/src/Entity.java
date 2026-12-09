import java.awt.Graphics;

public abstract class Entity {

    private int row;
    private int col;

    public Entity(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public void moveTo(int row, int col) {
        this.row = row;
        this.col = col;
    }

    
    public boolean isAt(Entity other) {
        return row == other.row && col == other.col;
    }

    
    public int distanceTo(Entity other) {
        return Math.abs(row - other.row) + Math.abs(col - other.col);
    }

    
    public abstract void draw(Graphics g, int x, int y, int size);

   
    public void update(GamePanel game) {
    }

    
    public String touchedBy(Player player) {
        return null;
    }
}

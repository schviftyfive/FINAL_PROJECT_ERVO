public abstract class Item extends Entity {

    private final String name;

    public Item(String name, int row, int col) {
        super(row, col);
        this.name = name;
    }

    public String getName() {
        return name;
    }
    
    public abstract String onPickup(Player player);

    @Override
    public final String touchedBy(Player player) {
        return onPickup(player);
    }
}

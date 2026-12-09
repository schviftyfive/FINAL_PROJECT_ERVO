public class Inventory<T extends Item> {

    private T[] items;
    private int count;

    @SuppressWarnings("unchecked")
    public Inventory() {
        
        items = (T[]) new Item[4];
    }

    public void add(T item) {
        if (count == items.length) {
            grow();
        }
        items[count] = item;
        count++;
    }


    public T remove(int index) {
        if (index < 0 || index >= count) {
            throw new IndexOutOfBoundsException("No item at index " + index);
        }
        T removed = items[index];
        
        for (int i = index; i < count - 1; i++) {
            items[i] = items[i + 1];
        }
        count--;
        items[count] = null;
        return removed;
    }

    public T get(int index) {
        if (index < 0 || index >= count) {
            throw new IndexOutOfBoundsException("No item at index " + index);
        }
        return items[index];
    }

    public int size() {
        return count;
    }

    
    public <S extends T> int countOf(Class<S> type) {
        int total = 0;
        
        for (int i = 0; i < count; i++) {
            
        	if (type.isInstance(items[i])) {
                total++;
            }
        }
        return total;
    }

    
    public <S extends T> boolean has(Class<S> type) {
        return countOf(type) > 0;
    }

    @SuppressWarnings("unchecked")
    private void grow() {
        T[] bigger = (T[]) new Item[items.length * 2];
        for (int i = 0; i < count; i++) {
            bigger[i] = items[i];
        }
        items = bigger;
    }
}

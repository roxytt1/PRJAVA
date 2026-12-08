package kz.javaworkshop;

public class Inventory {
    private final Item[] items;
    private final int maxWeightGrams;
    private int size;

    public Inventory(int capacity, int maxWeightGrams) {
        if (capacity < 1 || capacity > 20) {
            throw new IllegalArgumentException("Вместимость: 1-20");
        }
        if (maxWeightGrams < 1 || maxWeightGrams > 1_000_000) {
            throw new IllegalArgumentException("Лимит массы: 1-1000000");
        }
        this.items = new Item[capacity];
        this.maxWeightGrams = maxWeightGrams;
        this.size = 0;
    }

    public int totalWeight() {
        int sum = 0;
        for (int i = 0; i < size; i++) {
            sum += items[i].getWeightGrams();
        }
        return sum;
    }

    public int totalValue() {
        int sum = 0;
        for (int i = 0; i < size; i++) {
            sum += items[i].getValue();
        }
        return sum;
    }

    public boolean add(Item item) {
        if (item == null || size >= items.length) {
            return false;
        }
        if (totalWeight() + item.getWeightGrams() > maxWeightGrams) {
            return false;
        }
        items[size] = item;
        size++;
        return true;
    }

    public Item get(int index) {
        if (index < 0 || index >= size) {
            return null;
        }
        return items[index];
    }

    public Item remove(int index) {
        if (index < 0 || index >= size) {
            return null;
        }
        Item removed = items[index];
        for (int i = index; i < size - 1; i++) {
            items[i] = items[i + 1];
        }
        items[size - 1] = null;
        size--;
        return removed;
    }

    public int size() {
        return size;
    }

    public Item[] items() {
        Item[] copy = new Item[size];
        for (int i = 0; i < size; i++) {
            copy[i] = items[i];
        }
        return copy;
    }

    public Item[] snapshot() {
        return items();
    }
}

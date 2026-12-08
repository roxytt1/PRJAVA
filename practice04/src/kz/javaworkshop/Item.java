package kz.javaworkshop;

public abstract class Item {
    private final String name;
    private final int weightGrams;
    private final int value;

    protected Item(String name, int weightGrams, int value) {
        if (name == null) {
            throw new IllegalArgumentException("Имя предмета не может быть null");
        }
        String stripped = name.strip();
        if (stripped.length() < 1 || stripped.length() > 40) {
            throw new IllegalArgumentException("Имя предмета: 1-40 символов");
        }
        if (weightGrams < 1 || weightGrams > 100_000) {
            throw new IllegalArgumentException("Масса: 1-100000 г");
        }
        if (value < 0 || value > 1_000_000) {
            throw new IllegalArgumentException("Стоимость: 0-1000000");
        }
        this.name = stripped;
        this.weightGrams = weightGrams;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public int getWeightGrams() {
        return weightGrams;
    }

    public int getValue() {
        return value;
    }

    public abstract String describe();

    public int attackBonus() {
        return 0;
    }

    public int defenceBonus() {
        return 0;
    }
}

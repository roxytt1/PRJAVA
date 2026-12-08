package kz.javaworkshop;

public class Hero {
    private final String name;
    private final Inventory inventory;
    private final int maxHp;
    private int hp;

    public Hero(String name, int capacity, int maxWeightGrams, int maxHp) {
        if (name == null || name.strip().isEmpty()) {
            throw new IllegalArgumentException("Имя героя не может быть пустым");
        }
        if (maxHp < 1 || maxHp > 1000) {
            throw new IllegalArgumentException("Максимальное здоровье: 1-1000");
        }
        this.name = name.strip();
        this.inventory = new Inventory(capacity, maxWeightGrams);
        this.maxHp = maxHp;
        this.hp = maxHp;
    }

    public boolean pickUp(Item item) {
        return inventory.add(item);
    }

    public int itemCount() {
        return inventory.size();
    }

    public Item[] items() {
        return inventory.items();
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int attackPower() {
        int sum = 0;
        for (Item item : inventory.snapshot()) {
            sum += item.attackBonus();
        }
        return sum;
    }

    public int defencePower() {
        int sum = 0;
        for (Item item : inventory.snapshot()) {
            sum += item.defenceBonus();
        }
        return sum;
    }

    public int takeHit(int damage) {
        if (damage < 0 || damage > 1000) {
            throw new IllegalArgumentException("Урон удара: 0-1000");
        }
        int rawLoss = damage - defencePower();
        int loss = Math.max(0, Math.min(rawLoss, hp));
        hp -= loss;
        return loss;
    }

    public void heal(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Количество лечения не может быть отрицательным");
        }
        hp = Math.min(maxHp, hp + amount);
    }

    public boolean useItem(int index) {
        Item item = inventory.get(index);
        if (item instanceof Usable usable) {
            usable.use(this);
            inventory.remove(index);
            return true;
        }
        return false;
    }

    public String summary() {
        int count = inventory.size();
        String word = (count % 10 == 1 && count % 100 != 11) ? "предмет"
                : ((count % 10 >= 2 && count % 10 <= 4 && (count % 100 < 10 || count % 100 >= 20)) ? "предмета" : "предметов");
        return name + ": HP " + hp + "/" + maxHp
                + ", атака " + attackPower()
                + ", защита " + defencePower()
                + ", " + count + " " + word
                + ", " + inventory.totalWeight() + " г"
                + ", " + inventory.totalValue() + " монет";
    }
}

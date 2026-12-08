package kz.javaworkshop;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        runVariantA();
        System.out.println("--- Граничные проверки (Шаг 7) ---");
        runBoundaryChecks();
    }

    private static void runVariantA() {
        Hero aliya = new Hero("Алия", 4, 6000, 120);
        Hero daniyar = new Hero("Данияр", 2, 6000, 100);

        Weapon sword = new Weapon("Меч", 2500, 100, 12);
        Armor shield = new Armor("Щит", 3000, 80, 8);
        Potion potion = new Potion("Зелье", 500, 20, 30);

        System.out.println("Алия подбирает Меч: " + aliya.pickUp(sword));
        System.out.println("Алия подбирает Щит: " + aliya.pickUp(shield));
        System.out.println("Алия подбирает Зелье: " + aliya.pickUp(potion));

        printInventory(aliya);
        System.out.println(aliya.summary());

        int lossAliya = aliya.takeHit(50);
        System.out.println("Алия получает удар 50, потеряно HP: " + lossAliya);
        System.out.println(aliya.summary());

        System.out.println("Алия использует предмет 0: " + aliya.useItem(0));
        System.out.println("Алия использует предмет 2: " + aliya.useItem(2));
        System.out.println("Алия использует предмет 2: " + aliya.useItem(2));
        System.out.println(aliya.summary());

        Weapon torch = new Weapon("Факел", 200, 10, 3);
        Food bread = new Food("Хлеб", 300, 5, 10);

        System.out.println("Данияр подбирает Факел: " + daniyar.pickUp(torch));
        System.out.println("Данияр подбирает Хлеб: " + daniyar.pickUp(bread));
        printInventory(daniyar);

        int lossDaniyar = daniyar.takeHit(5);
        System.out.println("Данияр получает удар 5, потеряно HP: " + lossDaniyar);
        System.out.println("Данияр использует предмет 1: " + daniyar.useItem(1));
        System.out.println(daniyar.summary());
    }

    private static void printInventory(Hero hero) {
        Item[] list = hero.items();
        for (int i = 0; i < list.length; i++) {
            System.out.println(i + ". " + list[i].describe());
        }
    }

    private static void runBoundaryChecks() {
        Hero emptyHero = new Hero("Тест1", 3, 5000, 100);
        System.out.println("useItem(0) пустой: " + emptyHero.useItem(0) + ", HP=" + emptyHero.getHp());
        System.out.println("useItem(-1) пустой: " + emptyHero.useItem(-1) + ", HP=" + emptyHero.getHp());

        Hero fullHpHero = new Hero("Тест2", 2, 5000, 100);
        fullHpHero.pickUp(new Potion("Зелье", 500, 20, 30));
        System.out.println("Зелье при полном HP: " + fullHpHero.useItem(0)
                + ", предметов=" + fullHpHero.itemCount()
                + ", HP=" + fullHpHero.getHp() + "/" + fullHpHero.getMaxHp());

        Hero armoredHero = new Hero("Тест3", 2, 5000, 100);
        armoredHero.pickUp(new Armor("Щит", 2000, 50, 8));
        int weakHitLoss = armoredHero.takeHit(5);
        System.out.println("Удар 5 при защите 8: потеря=" + weakHitLoss + ", HP=" + armoredHero.getHp());

        Hero heavyHitHero = new Hero("Тест4", 2, 5000, 120);
        int fatalLoss = heavyHitHero.takeHit(1000);
        System.out.println("Удар 1000: потеря=" + fatalLoss + ", HP=" + heavyHitHero.getHp());

        heavyHitHero.heal(25);
        System.out.println("Лечение с 0 HP на 25: HP=" + heavyHitHero.getHp());

        Hero armorUseHero = new Hero("Тест5", 2, 5000, 100);
        armorUseHero.pickUp(new Armor("Кираса", 2000, 60, 10));
        Item[] beforeSnap = armorUseHero.items();
        boolean usedArmor = armorUseHero.useItem(0);
        Item[] afterSnap = armorUseHero.items();
        System.out.println("useItem() для брони: " + usedArmor
                + ", снимок совпадает=" + Arrays.equals(beforeSnap, afterSnap));

        try {
            new Weapon("Тест", 100, 10, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Урон 0 -> Исключение: " + e.getMessage());
        }
        try {
            new Armor("Тест", 100, 10, 101);
        } catch (IllegalArgumentException e) {
            System.out.println("Защита 101 -> Исключение: " + e.getMessage());
        }
        try {
            new Potion("Тест", 100, 10, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Лечение 0 -> Исключение: " + e.getMessage());
        }
        try {
            new Hero("Тест", 2, 5000, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("maxHp 0 -> Исключение: " + e.getMessage());
        }
        try {
            new Hero("Тест", 2, 5000, 1001);
        } catch (IllegalArgumentException e) {
            System.out.println("maxHp 1001 -> Исключение: " + e.getMessage());
        }
        try {
            new Hero("Тест", 2, 5000, 100).takeHit(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("Удар -1 -> Исключение: " + e.getMessage());
        }
        try {
            new Food("   ", 200, 10, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Имя из пробелов в Food -> Исключение: " + e.getMessage());
        }
    }
}

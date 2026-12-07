package kz.javaworkshop;

public class Main {

    public static void main(String[] args) {
        Hero daniyar = controlRun();
        scrollScenario(daniyar);

        emptyBackpackUse();
        potionAtFullHp();
        weakHit();
        deadlyHit();
        healFromZero();
        useArmor();
        badBonuses();
        badHero();
        blankFoodName();
    }

    // Шаг 6. Контрольный проход, вариант А
    private static Hero controlRun() {
        System.out.println("=== Контрольный проход ===");
        Hero aliya = new Hero("Алия", 4, 6000, 120);
        Hero daniyar = new Hero("Данияр", 2, 6000, 100);

        Item sword = new Weapon("Меч", 2500, 100, 12);
        Item shield = new Armor("Щит", 3000, 80, 8);
        Item potion = new Potion("Зелье", 500, 20, 30);
        System.out.println("Алия подбирает Меч: " + aliya.pickUp(sword));
        System.out.println("Алия подбирает Щит: " + aliya.pickUp(shield));
        System.out.println("Алия подбирает Зелье: " + aliya.pickUp(potion));
        printItems(aliya);
        printHero(aliya);

        int lost = aliya.takeHit(50);
        System.out.println("Алия получает удар 50, потеряно HP: " + lost);
        printHero(aliya);

        System.out.println("Алия использует предмет 0: " + aliya.useItem(0));
        System.out.println("Алия использует предмет 2: " + aliya.useItem(2));
        System.out.println("Алия использует предмет 2: " + aliya.useItem(2));
        printHero(aliya);

        System.out.println("Данияр подбирает Факел: " + daniyar.pickUp(new Weapon("Факел", 200, 10, 3)));
        System.out.println("Данияр подбирает Хлеб: " + daniyar.pickUp(new Food("Хлеб", 300, 5, 10)));
        printItems(daniyar);
        System.out.println("Данияр получает удар 5, потеряно HP: " + daniyar.takeHit(5));
        System.out.println("Данияр использует предмет 1: " + daniyar.useItem(1));
        printHero(daniyar);
        return daniyar;
    }

    // Доп. задание: магический свиток у Данияра
    private static void scrollScenario(Hero daniyar) {
        System.out.println("\n=== Свиток ===");
        Scroll scroll = new Scroll("Свиток исцеления", 100, 150, 25);
        System.out.println("Данияр подбирает свиток: " + daniyar.pickUp(scroll));
        printItems(daniyar);
        System.out.println("Данияр получает удар 30, потеряно HP: " + daniyar.takeHit(30));
        printHero(daniyar);
        int index = daniyar.itemCount() - 1; // свиток подобран последним
        System.out.println("Данияр использует предмет " + index + ": " + daniyar.useItem(index));
        printHero(daniyar);

        tryCreate("Свиток с силой 0", () -> new Scroll("Пустой свиток", 100, 10, 0));
        tryCreate("Свиток с силой 51", () -> new Scroll("Сильный свиток", 100, 10, 51));
    }

    // Шаг 7. Каждый сценарий на новых объектах
    private static void emptyBackpackUse() {
        System.out.println("\n=== useItem у пустого рюкзака ===");
        Hero hero = new Hero("Тест", 2, 1000, 100);
        System.out.println("useItem(0): " + hero.useItem(0));
        System.out.println("useItem(-1): " + hero.useItem(-1));
        printHero(hero);
    }

    private static void potionAtFullHp() {
        System.out.println("\n=== Зелье при полном здоровье ===");
        Hero hero = new Hero("Тест", 2, 1000, 100);
        hero.pickUp(new Potion("Зелье", 500, 20, 30));
        System.out.println("useItem(0): " + hero.useItem(0));
        printHero(hero);
    }

    private static void weakHit() {
        System.out.println("\n=== Удар слабее защиты ===");
        Hero hero = new Hero("Тест", 2, 5000, 100);
        hero.pickUp(new Armor("Щит", 3000, 80, 8));
        System.out.println("Удар 5, потеряно HP: " + hero.takeHit(5));
        printHero(hero);
    }

    private static void deadlyHit() {
        System.out.println("\n=== Удар 1000 ===");
        Hero hero = new Hero("Тест", 2, 1000, 100);
        hero.takeHit(30);
        System.out.println("Удар 1000, потеряно HP: " + hero.takeHit(1000));
        printHero(hero);
    }

    private static void healFromZero() {
        System.out.println("\n=== Лечение с нулевым здоровьем ===");
        Hero hero = new Hero("Тест", 2, 1000, 100);
        hero.takeHit(1000);
        hero.heal(15);
        printHero(hero);
    }

    private static void useArmor() {
        System.out.println("\n=== useItem для брони ===");
        Hero hero = new Hero("Тест", 2, 5000, 100);
        hero.pickUp(new Armor("Щит", 3000, 80, 8));
        Item[] before = hero.items();
        System.out.println("useItem(0): " + hero.useItem(0));
        System.out.println("Снимок совпадает с прежним: " + sameItems(before, hero.items()));
    }

    private static void badBonuses() {
        System.out.println("\n=== Урон, защита, лечение 0 и 101 ===");
        tryCreate("Урон 0", () -> new Weapon("Меч", 2500, 100, 0));
        tryCreate("Урон 101", () -> new Weapon("Меч", 2500, 100, 101));
        tryCreate("Защита 0", () -> new Armor("Щит", 3000, 80, 0));
        tryCreate("Защита 101", () -> new Armor("Щит", 3000, 80, 101));
        tryCreate("Лечение зелья 0", () -> new Potion("Зелье", 500, 20, 0));
        tryCreate("Лечение еды 101", () -> new Food("Хлеб", 300, 5, 101));
    }

    private static void badHero() {
        System.out.println("\n=== maxHp 0, 1001 и удар -1 ===");
        tryCreate("maxHp 0", () -> new Hero("Тест", 2, 1000, 0));
        tryCreate("maxHp 1001", () -> new Hero("Тест", 2, 1000, 1001));
        Hero hero = new Hero("Тест", 2, 1000, 100);
        tryCreate("Удар -1", () -> hero.takeHit(-1));
        tryCreate("Лечение -5", () -> hero.heal(-5));
    }

    private static void blankFoodName() {
        System.out.println("\n=== Имя еды из пробелов ===");
        tryCreate("Food(\"   \")", () -> new Food("   ", 300, 5, 10));
    }

    // Вспомогательные методы

    private static void printItems(Hero hero) {
        Item[] items = hero.items();
        for (int i = 0; i < items.length; i++) {
            System.out.println("  " + i + ". " + items[i].describe());
        }
    }

    private static void printHero(Hero hero) {
        System.out.println(hero.getName() + ": HP " + hero.getHp() + "/" + hero.getMaxHp()
                + ", атака " + hero.attackPower() + ", защита " + hero.defencePower()
                + ", " + hero.itemCount() + " предм., " + hero.totalWeightGrams() + " г, "
                + hero.totalValue() + " монет");
    }

    private static boolean sameItems(Item[] a, Item[] b) {
        if (a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }
        return true;
    }

    // перехват исключения здесь, чтобы следующие сценарии продолжили работу
    private static void tryCreate(String title, Runnable action) {
        try {
            action.run();
            System.out.println(title + ": исключения нет (а должно быть)");
        } catch (IllegalArgumentException ex) {
            System.out.println(title + ": IllegalArgumentException: " + ex.getMessage());
        }
    }
}

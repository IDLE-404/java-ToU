package kz.javaworkshop;

public class Main {

    public static void main(String[] args) {
        controlRun();
        twoNewHeroes();
        pickUpNull();
        exactWeight();
        overweight();
        snapshotChange();
        twoSnapshots();
        alias();
        sharedItem();
        badNames();
        boundaryNames();
        badInventory();
    }

    // Шаг 4. Контрольный проход, вариант А
    private static void controlRun() {
        System.out.println("проход");
        Hero aliya = new Hero("Алия", 4, 6000);
        Hero daniyar = new Hero("Данияр", 2, 6000);
        printHero(aliya);
        printHero(daniyar);

        Item sword = new Item("Меч", "weapon", 2500, 100);
        Item shield = new Item("Щит", "armor", 3000, 80);
        Item potion = new Item("Зелье", "potion", 500, 20);
        System.out.println("Алия подбирает Меч: " + aliya.pickUp(sword));
        System.out.println("Алия подбирает Щит: " + aliya.pickUp(shield));
        System.out.println("Алия подбирает Зелье: " + aliya.pickUp(potion));
        printHero(aliya);

        // Отказ по массе: 6000 + 1 > 6000, хотя четвёртая ячейка свободна
        Item feather = new Item("Перо", "potion", 1, 0);
        Item[] aliyaBefore = aliya.items();
        boolean featherAdded = aliya.pickUp(feather);
        System.out.println("Алия подбирает Перо: " + featherAdded);
        System.out.println("  те же предметы и порядок: " + sameItems(aliyaBefore, aliya.items()));
        printHero(aliya);
        printHero(daniyar);

        Item map = new Item("Карта", "armor", 100, 5);
        Item torch = new Item("Факел", "weapon", 200, 10);
        System.out.println("Данияр подбирает Карту: " + daniyar.pickUp(map));
        System.out.println("Данияр подбирает Факел: " + daniyar.pickUp(torch));

        // Отказ по ёмкости: 2 из 2 ячеек заняты, хотя 300 + 1 < 6000
        Item[] daniyarBefore = daniyar.items();
        boolean featherAdded2 = daniyar.pickUp(feather);
        System.out.println("Данияр подбирает Перо: " + featherAdded2);
        System.out.println("  те же предметы и порядок: " + sameItems(daniyarBefore, daniyar.items()));

        printHero(aliya);
        printHero(daniyar);
    }

    // Шаг 5. Каждый сценарий на новых объектах

    private static void twoNewHeroes() {
        System.out.println("\n=== Два новых героя, подбор только первым ===");
        Hero first = new Hero("Первый", 3, 1000);
        Hero second = new Hero("Второй", 3, 1000);
        System.out.println("Первый подбирает Кинжал: " + first.pickUp(new Item("Кинжал", "weapon", 300, 50)));
        printHero(first);
        printHero(second);
    }

    private static void pickUpNull() {
        System.out.println("\n=== pickUp(null) ===");
        Hero hero = new Hero("Тест", 3, 1000);
        hero.pickUp(new Item("Кинжал", "weapon", 300, 50));
        printHero(hero);
        System.out.println("Подбор null: " + hero.pickUp(null));
        printHero(hero);
    }

    private static void exactWeight() {
        System.out.println("\n=== 1 ячейка, лимит 100 г, предмет 100 г ===");
        Hero hero = new Hero("Тест", 1, 100);
        System.out.println("Подбор Гири 100 г: " + hero.pickUp(new Item("Гиря", "armor", 100, 1)));
        printHero(hero);
    }

    private static void overweight() {
        System.out.println("\n=== 2 ячейки, лимит 100 г, предмет 101 г ===");
        Hero hero = new Hero("Тест", 2, 100);
        System.out.println("Подбор Гири 101 г: " + hero.pickUp(new Item("Гиря", "armor", 101, 1)));
        printHero(hero);
    }

    private static void snapshotChange() {
        System.out.println("\n=== Замена items()[0] на null ===");
        Hero hero = new Hero("Тест", 3, 1000);
        Item dagger = new Item("Кинжал", "weapon", 300, 50);
        hero.pickUp(dagger);

        Item[] snapshot = hero.items();
        snapshot[0] = null;                // меняем только копию
        System.out.println("В новом снимке тот же Кинжал: " + (hero.items()[0] == dagger));
        printHero(hero);
    }

    private static void twoSnapshots() {
        System.out.println("\n=== Два снимка подряд ===");
        Hero hero = new Hero("Тест", 3, 1000);
        hero.pickUp(new Item("Кинжал", "weapon", 300, 50));
        hero.pickUp(new Item("Плащ", "armor", 400, 30));

        Item[] a = hero.items();
        Item[] b = hero.items();
        System.out.println("Разные массивы (a != b): " + (a != b));
        System.out.println("Те же ссылки в том же порядке: " + sameItems(a, b));
    }

    private static void alias() {
        System.out.println("\n=== alias = first ===");
        Hero first = new Hero("Алиас", 3, 1000);
        Hero alias = first;                        // копируется ссылка, герой тот же
        Hero other = new Hero("Алиас", 3, 1000);   // второй герой со своим рюкзаком

        alias.pickUp(new Item("Кинжал", "weapon", 300, 50));
        System.out.println("alias == first: " + (alias == first));
        System.out.println("Предметов у first: " + first.itemCount());
        System.out.println("Предметов у other: " + other.itemCount());
    }

    private static void sharedItem() {
        System.out.println("\n=== Один Item у двух героев ===");
        Item shared = new Item("Кинжал", "weapon", 300, 50);
        Hero first = new Hero("Первый", 2, 1000);
        Hero second = new Hero("Второй", 2, 1000);
        System.out.println("Первый подбирает: " + first.pickUp(shared));
        System.out.println("Второй подбирает: " + second.pickUp(shared));

        Item[] a = first.items();
        Item[] b = second.items();
        System.out.println("Разные массивы: " + (a != b));
        System.out.println("Ссылка на предмет одна: " + (a[0] == b[0]));
    }

    private static void badNames() {
        System.out.println("\n=== Недопустимые имена ===");
        tryCreateHero(null, 2, 100);
        tryCreateHero("     ", 2, 100);
        tryCreateHero("x".repeat(41), 2, 100);
    }

    private static void boundaryNames() {
        System.out.println("\n=== Имена длиной 1 и 40 после strip() ===");
        Hero one = new Hero("  Я  ", 2, 100);
        System.out.println("Имя \"" + one.getName() + "\", равно \"Я\": " + one.getName().equals("Я"));

        String forty = "x".repeat(40);
        Hero longName = new Hero("   " + forty + "   ", 2, 100);
        System.out.println("Длина имени: " + longName.getName().length()
                + ", пробелы убраны: " + longName.getName().equals(forty));
    }

    private static void badInventory() {
        System.out.println("\n=== Неверные параметры рюкзака ===");
        tryCreateHero("Тест", 0, 100);
        tryCreateHero("Тест", 21, 100);
        tryCreateHero("Тест", 2, 0);
        tryCreateHero("Тест", 2, 100_001);
    }

    // Вспомогательные методы

    private static void printHero(Hero hero) {
        System.out.println(hero.getName() + ": " + hero.itemCount() + " предм., "
                + hero.totalWeightGrams() + " г, " + hero.totalValue() + " монет");
        for (Item item : hero.items()) {
            System.out.println("    - " + item);
        }
    }

    // Сравниваем ссылки через ==: важно, что это те же самые объекты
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

    private static void tryCreateHero(String name, int capacity, int maxWeightGrams) {
        try {
            new Hero(name, capacity, maxWeightGrams);
            System.out.println("Герой создан (а не должен был)");
        } catch (IllegalArgumentException ex) {
            System.out.println("IllegalArgumentException: " + ex.getMessage());
        }
    }
}

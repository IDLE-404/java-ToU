package kz.javaworkshop;

public class Hero{

    private final String name;
    private final Inventory inventory;
    private final int maxHp;
    private int hp;

    public Hero(String name, int capacity, int maxWeightGrams, int maxHp){
        if (name == null || name.strip().isEmpty()){
            throw new IllegalArgumentException("Имя игрока пустое");
        }
        String normalized = name.strip();
        if (normalized.length() > 40){
            throw new IllegalArgumentException("Имя длиннее 40 сим.");
        }
        if (maxHp < 1 || maxHp > 1000){
            throw new IllegalArgumentException("Здоровье должно быть от 1 до 1000");
        }
        this.name = normalized;
        this.inventory = new Inventory(capacity, maxWeightGrams);
        this.maxHp = maxHp;
        this.hp = maxHp;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public boolean pickUp(Item item) {
        return inventory.add(item);
    }

    public int itemCount() {
        return inventory.size();
    }

    public int totalWeightGrams() {
        return inventory.totalWeightGrams();
    }

    public long totalValue() {
        return inventory.totalValue();
    }

    public Item[] items() {
        return inventory.snapshot();
    }

    // вклад считает сам предмет, тут без instanceof и без getType()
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

    // возвращает сколько hp реально потеряно
    public int takeHit(int damage) {
        if (damage < 0 || damage > 1000) {
            throw new IllegalArgumentException("Удар должен быть от 0 до 1000");
        }
        int loss = damage - defencePower();
        if (loss < 0) {
            loss = 0;
        }
        if (loss > hp) {
            loss = hp;
        }
        hp -= loss;
        return loss;
    }

    public void heal(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Лечение не может быть отрицательным");
        }
        hp = Math.min(maxHp, hp + amount);
    }

    // проверяем только интерфейс, а не конкретный класс предмета
    public boolean useItem(int index) {
        Item item = inventory.get(index); // при неверном индексе null, а null instanceof -> false
        if (item instanceof Usable usable) {
            usable.use(this);
            inventory.remove(index);
            return true;
        }
        return false;
    }
}

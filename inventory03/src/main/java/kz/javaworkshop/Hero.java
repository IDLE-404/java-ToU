package kz.javaworkshop;

public class Hero{

    private final String name;
    private final Inventory inventory;

    public Hero(String name, int capacity, int maxWeightGrams){
        if (name == null || name.strip().isEmpty()){
            throw new IllegalArgumentException("Имя игрока пустое");
        }
        String normalized = name.strip();
        if (normalized.length() > 40){
            throw new IllegalArgumentException("Имя длиннее 40 сим.");
        }
        this.name = normalized;
        this.inventory = new Inventory(capacity, maxWeightGrams);
    }

    public String getName() {
        return name;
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
}

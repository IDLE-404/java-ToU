package kz.javaworkshop;

// Предмет "вообще" не создаётся, только конкретный вид: Weapon, Armor, Potion, Food
public abstract class Item {
    private final String name;
    private final int weightGrams;
    private final int value;

    protected Item(String name, int weightGrams, int value) {
        if (name == null || name.strip().isEmpty()){
            throw new IllegalArgumentException("Имя предмета пусто");
        }
        String normalized = name.strip();
        if(normalized.length() > 40){
            throw new IllegalArgumentException("Имя длиннее 40 символов");
        }
        if(weightGrams < 1 || weightGrams > 100000){
            throw new IllegalArgumentException("Масса должна быть 1 до 100000 г");
        }
        if(value < 0 || value > 1000000){
            throw new IllegalArgumentException("Стоимость должна быть от 0 до 1000000");
        }
        this.name = normalized;
        this.value = value;
        this.weightGrams = weightGrams;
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

    // у каждого вида своё описание, общего нет
    public abstract String describe();

    // по умолчанию предмет ничего не даёт, оружие и броня переопределяют
    public int attackBonus() {
        return 0;
    }

    public int defenceBonus() {
        return 0;
    }

    @Override
    public String toString() {
        return describe();
    }
}

package kz.javaworkshop;

// доп. задание: свиток. Hero, Inventory и Usable не трогали
public class Scroll extends Item implements Usable {
    private final int spellPower;

    public Scroll(String name, int weightGrams, int value, int spellPower) {
        super(name, weightGrams, value);
        if (spellPower < 1 || spellPower > 50) {
            throw new IllegalArgumentException("Сила заклинания: 1-50");
        }
        this.spellPower = spellPower;
    }

    public int getSpellPower() {
        return spellPower;
    }

    @Override
    public String describe() {
        return getName() + ": свиток, магия " + spellPower + "; "
                + getWeightGrams() + " г; стоимость " + getValue();
    }

    @Override
    public void use(Hero hero) {
        System.out.println("Прочитано заклинание из свитка «" + getName() + "»!");
        hero.heal(spellPower);
    }
}

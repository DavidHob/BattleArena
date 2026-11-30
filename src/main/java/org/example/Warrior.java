package org.example;

public class Warrior extends ArenaCharacter {

    private boolean defending;

    public Warrior(String name) {
        super(name, 120);
    }

    @Override
    public void attack(ArenaCharacter opponent) {
        opponent.takeDamage(10);
    }

    public void defending() {
        defending = true;
    }

    @Override
    public void takeDamage(int amount) {
        if (defending) {
            // Heltalsdivision avrundar nedåt vid positiv, udda skada.
            amount = amount / 2;

            // Skölden skyddar bara mot en träff.
            defending = false;
        }

        super.takeDamage(amount);
    }

    @Override
    public String useSpecialAbility(ArenaCharacter opponent) {
        defending();
        return getName() + " höjer skölden. Nästa träff gör 50% skada.";
    }
}
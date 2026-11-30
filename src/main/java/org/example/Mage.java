package org.example;

public class Mage extends ArenaCharacter implements Healer {

    public Mage(String name) {
        super(name, 90);
    }

    @Override
    public void attack(ArenaCharacter opponent) {
        opponent.takeDamage(15);
    }

    @Override
    public void heal() {
        restoreHealth(20);
    }

    @Override
    public String useSpecialAbility(ArenaCharacter opponent) {
        int healthBefore = getHealth();
        heal();

        // Räknar faktisk läkning eftersom max-HP kan begränsa den.
        int healthRestored = getHealth() - healthBefore;

        return getName() + " återfick " + healthRestored + " HP.";
    }
}
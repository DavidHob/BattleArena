package org.example;

public class Archer extends ArenaCharacter {

    public Archer(String name) {
        super(name, 100);
    }

    @Override
    public void attack(ArenaCharacter opponent) {
        opponent.takeDamage(12);
    }

    public void powerShot(ArenaCharacter opponent) {
        opponent.takeDamage(24);
    }

    @Override
    public String useSpecialAbility(ArenaCharacter opponent) {
        int healthBefore = opponent.getHealth();
        powerShot(opponent);

        // Visar faktisk HP-förlust efter exempelvis sköld och gränsen vid 0 HP.
        int healthLoss = healthBefore - opponent.getHealth();

        return getName() + " använde powershot och gjorde "
                + healthLoss + " dmg.";
    }
}
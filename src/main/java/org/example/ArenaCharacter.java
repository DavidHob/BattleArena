package org.example;

public abstract class ArenaCharacter {

    private static final int SPECIAL_MANA_COST = 20;

    private String name;
    private int health;
    private final int maxHealth;
    private int mana = 60;

    public ArenaCharacter(String name, int health) {
        this.name = name;
        this.health = health;
        this.maxHealth = health;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getMana() {
        return mana;
    }

    public void takeDamage(int damage) {
        health -= damage;

        if (health < 0) {
            health = 0;
        }
    }

    public boolean isDefeated() {
        return health == 0;
    }

    public abstract void attack(ArenaCharacter opponent);

    public abstract String useSpecialAbility(ArenaCharacter opponent);

    public void restoreHealth(int amount) {
        health += amount;

        if (health > maxHealth) {
            health = maxHealth;
        }
    }

    // Drar bara mana om hela kostnaden kan betalas.
    public boolean trySpendMana() {
        if (mana < SPECIAL_MANA_COST) {
            return false;
        }

        mana -= SPECIAL_MANA_COST;
        return true;
    }
}
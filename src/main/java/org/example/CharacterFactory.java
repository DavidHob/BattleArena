package org.example;

import java.util.Random;

public class CharacterFactory {

    private static final Random RANDOM = new Random();

    public static ArenaCharacter createCharacter(String name, String choice) {
        switch (choice) {
            case "1":
                return new Warrior(name);
            case "2":
                return new Mage(name);
            case "3":
                return new Archer(name);
            default:
                throw new IllegalArgumentException("Ogiltigt karaktärsval");
        }
    }

    public static ArenaCharacter createRandomCharacter(String name) {
        int choice = RANDOM.nextInt(3) + 1;
        return createCharacter(name, String.valueOf(choice));
    }
}

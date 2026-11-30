
package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CharacterFactoryTest {

    @Test
    void choice1CreatesWarrior() {
        ArenaCharacter character =
                CharacterFactory.createCharacter("Test", "1");

        assertInstanceOf(Warrior.class, character);
    }

    @Test
    void choice2CreatesMage() {
        ArenaCharacter character =
                CharacterFactory.createCharacter("Test", "2");

        assertInstanceOf(Mage.class, character);
    }

    @Test
    void choice3CreatesArcher() {
        ArenaCharacter character =
                CharacterFactory.createCharacter("Test", "3");

        assertInstanceOf(Archer.class, character);
    }

    @Test
    void invalidChoiceThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> CharacterFactory.createCharacter("Test", "4"));
    }

    @Test
    void randomCharacterIsOneOfTheThreeTypes() {
        ArenaCharacter character =
                CharacterFactory.createRandomCharacter("Datorn");

        assertTrue(
                character instanceof Warrior
                        || character instanceof Mage
                        || character instanceof Archer
        );
    }
}


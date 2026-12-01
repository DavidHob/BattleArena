package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ArenaCharacterTest {

    @Test
    void healthDoesNotGoBelowZero() {
        Warrior warrior1 = new Warrior("Test1");

        warrior1.takeDamage(150);

        assertEquals(0, warrior1.getHealth());
    }

    @Test
    void healthGetsReduced() {
        Warrior warrior2 = new Warrior("Test2");

        warrior2.takeDamage(30);

        assertEquals(90, warrior2.getHealth());
    }

    @Test
    void characterDefeated() {
        Warrior warrior3 = new Warrior("Test3");

        warrior3.takeDamage(120);

        assertTrue(warrior3.isDefeated());
    }

    @Test
    void attacking() {
        Warrior warrior4 = new Warrior("Test4");
        Warrior warrior5 = new Warrior("Test5");

        warrior4.attack(warrior5);

        assertEquals(110, warrior5.getHealth());
    }

    @Test
    void polymorph() {
        // Archers attack ska användas även via typen ArenaCharacter.
        ArenaCharacter archer1 = new Archer("Test6");
        Warrior opponent = new Warrior("Test7");

        archer1.attack(opponent);

        assertEquals(108, opponent.getHealth());
    }

    @Test
    void restoringHealth() {
        Mage mage1 = new Mage("Test8");

        mage1.takeDamage(10);
        mage1.restoreHealth(20);

        // Läkningen ska stanna vid Mages max-HP.
        assertEquals(90, mage1.getHealth());
    }

    @Test
    void restoreingHealth2() {
        Mage mage2 = new Mage("Test9");
        Healer healer1 = mage2;

        mage2.takeDamage(30);
        healer1.heal();

        assertEquals(80, mage2.getHealth());
    }

    @Test
    void defendHalvesDmg() {
        Warrior warrior6 = new Warrior("Test10");

        warrior6.defending();
        warrior6.takeDamage(20);

        assertEquals(110, warrior6.getHealth());

        // Skölden ska vara förbrukad efter första träffen.
        warrior6.takeDamage(20);

        assertEquals(90, warrior6.getHealth());
    }
}
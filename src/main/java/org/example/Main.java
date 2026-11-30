package org.example;

import javax.swing.JOptionPane;

public class Main {

    static void main() {
        while (true) {
            String menuChoice = JOptionPane.showInputDialog(
                    "1. Spela Match/2. Visa Matchhistorik");

            if (menuChoice == null) {
                return;
            }

            if ("2".equals(menuChoice)) {
                MatchHistory.showHistory();
                continue;
            }

            if (!"1".equals(menuChoice)) {
                JOptionPane.showMessageDialog(null, "Välj 1 eller 2.");
                continue;
            }

            String playerName = askPlayerName();

            if (playerName == null) {
                return;
            }

            String characterChoice = JOptionPane.showInputDialog(
                    "Välj karaktär:\n1. Warrior\n2. Mage\n3. Archer");

            if (characterChoice == null) {
                return;
            }

            ArenaCharacter player;

            try {
                player = CharacterFactory.createCharacter(
                        playerName, characterChoice);
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(
                        null, "Fel input - välj mellan 1-3");
                continue;
            }

            ArenaCharacter computer =
                    CharacterFactory.createRandomCharacter("Datorn");

            Battle battle = new Battle();
            ArenaCharacter matchWinner = battle.play(player, computer);

            // En avbruten match ska inte skickas till servern.
            if (matchWinner == null) {
                return;
            }

            String matchResult = "Spelare: " + player.getName()
                    + " | Vinnare: " + matchWinner.getName();

            MatchClient client = new MatchClient();
            client.sendResult(matchResult);
        }
    }

    private static String askPlayerName() {
        String playerName = JOptionPane.showInputDialog("Vad vill du heta?");

        while (playerName != null && playerName.isBlank()) {
            JOptionPane.showMessageDialog(
                    null, "Du skrev inget namn försök igen.");
            playerName = JOptionPane.showInputDialog("Vad vill du heta?");
        }

        return playerName;
    }
}
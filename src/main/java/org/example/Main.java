// Placerar klassen i paketet org.example.
package org.example;

// Importerar JOptionPane för spelets dialogrutor.
import javax.swing.JOptionPane;


// Main visar menyn, skapar karaktärerna och startar matchen.
public class Main {

    // JVM anropar main() när du startar spelet.
    static void main() {
        // Varje nytt varv börjar med att visa huvudmenyn.
        while (true) {
            // Visar huvudmenyn och sparar spelarens svar som text.
            String menuChoice = JOptionPane.showInputDialog("1. Spela Match/2. Visa Matchhistorik");

            // Avbryt eller stängning av dialogrutan ger null.
            if (menuChoice == null) {
                // Avslutar main() och därmed spelet.
                return;
            } // Slut på kontrollen för Avbryt.

            // Kontrollerar om spelaren valde matchhistorik.
            if ("2".equals(menuChoice)) {
                // Ber MatchHistory att läsa och visa sparade matcher.
                MatchHistory.showHistory();
                // Går tillbaka till huvudmenyn när historikrutan stängs.
                continue;
            } // Slut på historikvalet.

            // Här är "1" det enda giltiga valet som återstår.
            if (!"1".equals(menuChoice)) {
                // Visar vilka val som är giltiga.
                JOptionPane.showMessageDialog(null, "Välj 1 eller 2.");
                // Hoppar över matchstarten och visar huvudmenyn igen.
                continue;
            } // Slut på kontrollen för ogiltiga menyval.

            // Frågar vad spelarens karaktär ska heta.
            String playerName = JOptionPane.showInputDialog("Vad vill du heta?");

            // Frågar igen vid tomt namn eller bara blanktecken.
            while (playerName != null && playerName.isBlank()) {
                // Förklarar varför spelaren får frågan igen.
                JOptionPane.showMessageDialog(null, "Du skrev inget namn försök igen.");
                // Sparar det nya svaret i samma variabel.
                playerName = JOptionPane.showInputDialog("Vad vill du heta?");
            } // Slut på namnloopen.

            // Kontrollerar om spelaren avbröt namnfrågan.
            if (playerName == null) {
                // Avslutar spelet utan att starta en match.
                return;
            } // Slut på kontrollen av namnfrågan.

            // Visar karaktärsvalen och sparar svaret som text.
            String characterChoice = JOptionPane.showInputDialog(
                    // Varje \n börjar en ny rad i dialogrutan.
                    "Välj karaktär:\n1. Warrior\n2. Mage\n3. Archer"
            ); // Slut på anropet som visar karaktärsvalen.

            // Kontrollerar om spelaren avbröt karaktärsvalet.
            if (characterChoice == null) {
                // Avslutar spelet.
                return;
            } // Slut på kontrollen för Avbryt.

            // ArenaCharacter är den gemensamma typen för alla tre karaktärerna.
            ArenaCharacter player;

            try {
                player = CharacterFactory.createCharacter(playerName, characterChoice);
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(null, "Fel input - välj mellan 1-3");
                continue;
            }

            ArenaCharacter player2 = CharacterFactory.createRandomCharacter("Datorn");

            // Skapar objektet som ska köra matchen.
            Battle battle1 = new Battle();
            // Kör matchen och sparar vinnaren som play() returnerar.
            ArenaCharacter winner = battle1.play(player, player2);

            // play() returnerar null om spelaren avbryter matchen.
            if (winner == null) {
                // Avslutar spelet utan att skicka något matchresultat.
                return;
            } // Slut på kontrollen av matchens resultat.

            // Sätter ihop spelarnamnet och vinnarens namn till en textrad.
            String matchResult = "Spelare: " + player.getName() + " | Vinnare: " + winner.getName();

            // Skapar klienten som kan ansluta till matchservern.
            MatchClient client = new MatchClient();
            // Försöker skicka resultatet till servern för sparning.
            client.sendResult(matchResult);
        } // Nästa varv visar huvudmenyn igen.
    } // Slut på main().
} // Slut på klassen Main.
package org.example;

import javax.swing.JOptionPane;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class MatchHistory {

    public static void showHistory() {
        // Sökvägen utgår från programmets arbetsmapp.
        Path historyPath = Path.of("match-history.txt");

        try {
            String history = Files.readString(historyPath);
            JOptionPane.showMessageDialog(null, history);
        } catch (IOException e) {
            System.out.println("Kunde inte läsa matchhistoriken");
        }
    }
}
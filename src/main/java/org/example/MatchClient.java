package org.example;

import javax.swing.JOptionPane;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class MatchClient {

    public void sendResult(String matchResult) {
        // Anslutningen stängs automatiskt när blocket lämnas.
        try (Socket socket = new Socket("localhost", 9999)) {
            DataOutputStream output =
                    new DataOutputStream(socket.getOutputStream());

            output.writeUTF(matchResult);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                    null, "Kunde inte ansluta till matchservern.");
        }
    }
}
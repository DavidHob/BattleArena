package org.example;

import java.io.DataInputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class MatchServer {

    static void main() {
        try (ServerSocket serverSocket = new ServerSocket(9999)) {
            while (true) {
                Socket clientSocket = serverSocket.accept();

                // Klienttråden låter huvudtråden ta emot fler anslutningar.
                Thread clientThread =
                        new Thread(() -> handleClient(clientSocket));
                clientThread.start();
            }
        } catch (IOException e) {
            System.err.println("Fel i matchservern: " + e.getMessage());
        }
    }

    private static void handleClient(Socket clientSocket) {
        try (clientSocket) {
            DataInputStream input =
                    new DataInputStream(clientSocket.getInputStream());

            String matchResult = input.readUTF();
            System.out.println("Servern tog emot: " + matchResult);

            saveResult(matchResult);
        } catch (IOException e) {
            System.err.println("Fel i matchservern: " + e.getMessage());
        }
    }

    private static void saveResult(String matchResult) throws IOException {
        Path historyPath = Path.of("match-history.txt");

        // Alla klienttrådar använder samma lås vid filskrivningen.
        synchronized (MatchServer.class) {
            Files.writeString(
                    historyPath,
                    matchResult + System.lineSeparator(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        }
    }
}
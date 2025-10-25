package clientPackage;

import java.io.*;
import java.net.Socket;

public class ClientProcess implements Runnable {
    private final Socket clientSocket;
    private final int clientNumber;

    public ClientProcess(Socket socket, int clientNumber) {
        this.clientSocket = socket;
        this.clientNumber = clientNumber;
    }

    @Override
    public void run() {
        try (PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
        ) {
            out.println("Vous êtes le client n°" + clientNumber); 
            String inputLine;
            while ((inputLine = in.readLine()) != null) {
                System.out.println("Reçu du client " + clientNumber + ": " + inputLine);
                if ("exit".equalsIgnoreCase(inputLine)) {
                    break;
                }
                out.println("Serveur a reçu : " + inputLine); 
            }
        } catch (IOException e) {
            System.err.println("Erreur de communication avec le client " + clientNumber + ": " + e.getMessage());
        } finally {
            try {
                clientSocket.close();
                System.out.println("Client " + clientNumber + " déconnecté.");
            } catch (IOException ex) {
                System.err.println("Erreur lors de la fermeture du socket du client " + clientNumber + ": " + ex.getMessage());
            }
        }
    }
}

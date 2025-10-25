package serverPackage;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import clientPackage.ClientProcess;

public class Serveur {

    private static final int PORT = 12345; 
    private static int clientCount = 0; 
    private final ExecutorService executor = Executors.newFixedThreadPool(10); // Pool de threads

    public void démarrer() {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Serveur démarré et en attente de connexions sur le port " + PORT);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                clientCount++;
                System.out.println("Nouveau client connecté : " + clientSocket.getRemoteSocketAddress() + " (Client n°" + clientCount + ")");

                ClientProcess clientProcess = new ClientProcess(clientSocket, clientCount);
                executor.execute(clientProcess);
            }
        } catch (IOException e) {
            System.err.println("Erreur du serveur : " + e.getMessage());
        } finally {
            executor.shutdown(); 
        }
    }

    public static void main(String[] args) {
        Serveur serveur = new Serveur();
        serveur.démarrer();
    }
}

package serverPackage;

import java.net.*;
import java.io.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ServeurCalculatrice {

    private static final int PORT = 12345;
    private ExecutorService pool = Executors.newFixedThreadPool(10);

    public void demarrer() {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Serveur calculatrice en écoute sur le port " + PORT);
            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Nouveau client connecté : " + socket.getRemoteSocketAddress());
                pool.execute(new ClientProcessCalculatrice(socket));
            }
        } catch (IOException e) {
            System.err.println("Erreur serveur : " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new ServeurCalculatrice().demarrer();
    }
}

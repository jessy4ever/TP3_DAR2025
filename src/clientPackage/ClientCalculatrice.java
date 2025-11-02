package clientPackage;

import java.io.*;
import java.net.*;
import java.util.Scanner;
import serverPackage.Operation;

public class ClientCalculatrice {
    private static final String SERVER_IP = "localhost";
    private static final int PORT = 12345;

    public static void main(String[] args) {
        try (Socket socket = new Socket(SERVER_IP, PORT);
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
             Scanner sc = new Scanner(System.in)) {

            System.out.println("Connecté au serveur calculatrice !");
            while (true) {
                System.out.print("Entrez une opération (ex: 5 + 3) ou 'exit' : ");
                String ligne = sc.nextLine();
                if ("exit".equalsIgnoreCase(ligne)) break;

                String[] parts = ligne.split(" ");
                if (parts.length != 3) {
                    System.out.println("Format invalide !");
                    continue;
                }

                double a = Double.parseDouble(parts[0]);
                String op = parts[1];
                double b = Double.parseDouble(parts[2]);

                out.writeObject(new Operation(a, b, op));
                out.flush();

                Resultat r = (Resultat) in.readObject();
                System.out.println(r.getMessage());
            }
        } catch (Exception e) {
            System.err.println("Erreur client : " + e.getMessage());
        }
    }
}

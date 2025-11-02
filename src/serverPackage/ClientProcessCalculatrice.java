package serverPackage;

import java.io.*;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;
import clientPackage.Resultat;

public class ClientProcessCalculatrice implements Runnable {
    private Socket clientSocket;
    private static AtomicInteger compteurGlobal = new AtomicInteger(0);

    public ClientProcessCalculatrice(Socket socket) {
        this.clientSocket = socket;
    }

    @Override
    public void run() {
        try (ObjectInputStream in = new ObjectInputStream(clientSocket.getInputStream());
             ObjectOutputStream out = new ObjectOutputStream(clientSocket.getOutputStream())) {

            Object obj;
            while ((obj = in.readObject()) != null) {
                if (obj instanceof Operation) {
                    Operation op = (Operation) obj;
                    double res = calculer(op.getOp1(), op.getOp2(), op.getOperateur());
                    int total = compteurGlobal.incrementAndGet(); // synchronisé
                    System.out.println("Nouvelle opération (" + op.getOperateur() + "), compteur global : " + total);
                    out.writeObject(new Resultat(res, "Résultat = " + res));
                }
            }
        } catch (Exception e) {
            System.out.println("Client déconnecté : " + e.getMessage());
        }
    }

    private double calculer(double a, double b, String op) {
        return switch (op) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> (b != 0) ? a / b : Double.NaN;
            default -> Double.NaN;
        };
    }
}

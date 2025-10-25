package clientPackage;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {

    private static final String SERVER_ADDRESS = "localhost"; 
    private static final int PORT = 12345; 

    public static void main(String[] args) {
        try (
            Socket socket = new Socket(SERVER_ADDRESS, PORT);
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            Scanner scanner = new Scanner(System.in)
        ) {
            String serverResponse;
            while ((serverResponse = in.readLine()) != null) {
                System.out.println(serverResponse); 

                if (serverResponse.startsWith("Vous êtes le client n°")) {

                    String message;
                    while (true) {
                        System.out.print("Entrez un message (ou 'exit' pour quitter) : ");
                        message = scanner.nextLine();
                        out.println(message);
                        if ("exit".equalsIgnoreCase(message)) {
                            break;
                        }
                    }
                    break;
                }
            }
        } catch (UnknownHostException e) {
            System.err.println("Hôte inconnu : " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Erreur d'E/S : " + e.getMessage());
        }
    }
}

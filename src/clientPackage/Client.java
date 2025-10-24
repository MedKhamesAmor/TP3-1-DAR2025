package clientPackage;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        Socket socket = null;
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Client trying to connect...");
            socket = new Socket("localhost", 1234);
            System.out.println("Client connected successfully!");

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            String welcomeMessage = in.readLine();
            System.out.println("Server: " + welcomeMessage);

            String message;
            while (true) {
                System.out.print("Enter message or 'quit': ");
                message = scanner.nextLine().trim();

                if (message.equalsIgnoreCase("quit")) {
                    out.println("quit");
                    break;
                }

                out.println(message);
                String response = in.readLine();
                System.out.println("Server: " + response);
            }

        } catch (IOException e) {
            System.err.println("Connection error: " + e.getMessage());
        } finally {
            try {
                if (socket != null) socket.close();
                scanner.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
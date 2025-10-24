package serverPackage;

import java.io.*;
import java.net.*;

public class MultiThreadedServer {
    private static int clientCounter = 0;

    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(1234);
            System.out.println("Multi-threaded Server started on port 1234");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                clientCounter++;

                ClientHandler clientHandler = new ClientHandler(clientSocket, clientCounter);
                Thread thread = new Thread(clientHandler);
                thread.start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

class ClientHandler implements Runnable {
    private Socket clientSocket;
    private int clientNumber;

    public ClientHandler(Socket socket, int clientNumber) {
        this.clientSocket = socket;
        this.clientNumber = clientNumber;
    }

    @Override
    public void run() {
        try {
            String clientIP = clientSocket.getRemoteSocketAddress().toString();
            System.out.println("Client #" + clientNumber + " connected from: " + clientIP);

            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

            out.println("You are client #" + clientNumber);

            String inputLine;
            while ((inputLine = in.readLine()) != null) {
                System.out.println("Client #" + clientNumber + " sent: " + inputLine);

                if (inputLine.equalsIgnoreCase("quit")) {
                    break;
                }

                out.println("Echo: " + inputLine);
            }

            System.out.println("Client #" + clientNumber + " disconnected");
            clientSocket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
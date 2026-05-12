package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class Server {

    static ArrayList<PrintWriter> clients = new ArrayList<>();
    public static void main(String[] args) throws IOException {
        int port = 5100;
        ServerSocket serverSocket = new ServerSocket(port);
        System.out.println("Server listening on port " + port);
        while (true) {
            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connected");
            new Thread(() -> {
                try {
                    BufferedReader in = new BufferedReader(
                            new InputStreamReader(
                                    clientSocket.getInputStream()));
                    PrintWriter out = new PrintWriter(
                            clientSocket.getOutputStream(),
                            true);
                    clients.add(out);
                    String message;
                    while ((message = in.readLine()) != null) {
                        System.out.println("Client says: " + message);
                        for (PrintWriter client : clients) {
                            if (client != out) {
                                client.println(message);
                            }
                        }
                    }
                    clientSocket.close();
                } catch (IOException e) {
                    System.out.println("Client disconnected");
                }
            }).start();
        }
    }
}
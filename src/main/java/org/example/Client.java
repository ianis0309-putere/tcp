package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {
    public static void main(String[] args) throws IOException {

        Socket socket = new Socket("localhost", 5100);
        BufferedReader serverIn = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter serverOut = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Connected to server!");

        new Thread(() -> {
            String response;
            try {
                while ((response = serverIn.readLine()) != null) {
                    System.out.println("\nMessage: " + response);
                    System.out.print("You: ");
                }
            } catch (IOException e) {
                System.out.println("Disconnected from server");
            }
        }).start();
        while (true) {
            System.out.print("You: ");
            String userMessage = userInput.readLine();
            if (userMessage.equalsIgnoreCase("exit")) {
                socket.close();
                break;
            }
            serverOut.println(userMessage);
        }
    }
}
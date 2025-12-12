package com.example.demo;

import java.io.*;
import java.net.Socket;

/**
 * Client application that connects to the server
 * Requests HTML files and sends confirmation messages
 */
public class Client {
    
    private static final String SERVER_IP = "127.0.0.1"; // Change to actual server IP
    private static final int SERVER_PORT = 8080;
    private static final String REQUESTED_FILE = "323232605.html";
    private static final String CONFIRMATION_MESSAGE = 
        "I RECEIVED THE INFORMATION OF STUDENT's PROJECT GROUP";
    
    public static void main(String[] args) {
        Socket socket = null;
        
        try {
            System.out.println("========================================");
            System.out.println("       CLIENT STARTED");
            System.out.println("========================================");
            System.out.println("Connecting to server at " + SERVER_IP + ":" + SERVER_PORT);
            
            // Connect to server
            socket = new Socket(SERVER_IP, SERVER_PORT);
            System.out.println("Connected to server successfully!\n");
            
            // Setup input and output streams
            PrintWriter out = new PrintWriter(
                socket.getOutputStream(), true
            );
            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );
            
            // Send the requested filename to server
            System.out.println("Requesting file: " + REQUESTED_FILE);
            out.println(REQUESTED_FILE);
            
            // Read the file size
            String sizeStr = in.readLine();
            
            if (sizeStr.startsWith("ERROR")) {
                System.out.println("Server response: " + sizeStr);
                return;
            }
            
            int fileSize = Integer.parseInt(sizeStr);
            System.out.println("Expected file size: " + fileSize + " bytes");
            System.out.println("Receiving HTML content...\n");
            
            // Read the HTML content
            char[] buffer = new char[fileSize];
            int charsRead = in.read(buffer, 0, fileSize);
            String htmlContent = new String(buffer, 0, charsRead);
            
            // Display the received HTML content
            System.out.println("========================================");
            System.out.println("RECEIVED HTML CONTENT:");
            System.out.println("========================================");
            System.out.println(htmlContent);
            System.out.println("========================================\n");
            
            // Save the HTML file to disk
            String outputFileName = "received_" + REQUESTED_FILE;
            try (FileWriter fileWriter = new FileWriter(outputFileName)) {
                fileWriter.write(htmlContent);
                System.out.println("HTML content saved to: " + outputFileName);
            }
            
            // Send confirmation message to server
            System.out.println("\nSending confirmation to server...");
            out.println(CONFIRMATION_MESSAGE);
            System.out.println("Confirmation sent: " + CONFIRMATION_MESSAGE);
            
            // Close connections
            in.close();
            out.close();
            
            System.out.println("\nConnection closed successfully.");
            System.out.println("========================================");
            
        } catch (IOException e) {
            System.err.println("Client error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Ensure socket is closed
            if (socket != null && !socket.isClosed()) {
                try {
                    socket.close();
                } catch (IOException e) {
                    System.err.println("Error closing socket: " + e.getMessage());
                }
            }
        }
    }
}
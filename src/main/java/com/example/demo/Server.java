package com.example.demo;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Server application that listens for client connections
 * Serves HTML files and receives confirmation messages
 */
public class Server {
    
    private static final int PORT = 8080;
    private static final String SERVER_DIRECTORY = "./";
    
    public static void main(String[] args) {
        ServerSocket serverSocket = null;
        
        try {
            // Create server socket
            serverSocket = new ServerSocket(PORT);
            System.out.println("========================================");
            System.out.println("       SERVER STARTED");
            System.out.println("========================================");
            System.out.println("Server is listening on port: " + PORT);
            System.out.println("Waiting for client connection...\n");
            
            // Wait for client connection (blocking call)
            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connected from: " + 
                             clientSocket.getInetAddress().getHostAddress());
            System.out.println("----------------------------------------\n");
            
            // Setup input and output streams
            BufferedReader in = new BufferedReader(
                new InputStreamReader(clientSocket.getInputStream())
            );
            PrintWriter out = new PrintWriter(
                clientSocket.getOutputStream(), true
            );
            
            // Receive the requested filename from client
            String requestedFile = in.readLine();
            System.out.println("Client requested file: " + requestedFile);
            
            // Read the HTML file from disk
            String filePath = SERVER_DIRECTORY + requestedFile;
            File file = new File(filePath);
            
            if (file.exists() && file.isFile()) {
                // Read file content
                String htmlContent = new String(
                    Files.readAllBytes(Paths.get(filePath))
                );
                
                System.out.println("File found. Sending content to client...");
                
                // Send file size first (for client to know when to stop reading)
                out.println(htmlContent.length());
                
                // Send the HTML content
                out.println(htmlContent);
                out.flush();
                
                System.out.println("File sent successfully.");
                System.out.println("Waiting for confirmation...\n");
                
                // Wait for confirmation message from client
                String confirmation = in.readLine();
                
                // Display confirmation on server console
                System.out.println("========================================");
                System.out.println("CONFIRMATION RECEIVED FROM CLIENT:");
                System.out.println("========================================");
                System.out.println(confirmation);
                System.out.println("========================================\n");
                
            } else {
                System.out.println("Error: File not found - " + requestedFile);
                out.println("ERROR: File not found");
            }
            
            // Close connections
            in.close();
            out.close();
            clientSocket.close();
            
            System.out.println("Connection closed.");
            System.out.println("Server shutting down...");
            
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Ensure server socket is closed
            if (serverSocket != null && !serverSocket.isClosed()) {
                try {
                    serverSocket.close();
                } catch (IOException e) {
                    System.err.println("Error closing server socket: " + e.getMessage());
                }
            }
        }
    }
}
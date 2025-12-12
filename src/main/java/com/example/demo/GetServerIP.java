package com.example.demo;

import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * Utility class to retrieve and display the current machine's IP address
 * This IP will be used by clients to connect to the server
 */
public class GetServerIP {
    
    public static void main(String[] args) {
        try {
            // Get the local host information
            InetAddress localHost = InetAddress.getLocalHost();
            
            // Display server information
            System.out.println("========================================");
            System.out.println("       SERVER IP INFORMATION");
            System.out.println("========================================");
            System.out.println("Host Name: " + localHost.getHostName());
            System.out.println("IP Address: " + localHost.getHostAddress());
            System.out.println("========================================");
            System.out.println("\nUse this IP address for client connections.");
            System.out.println("Note: For localhost testing, use 127.0.0.1");
            
        } catch (UnknownHostException e) {
            System.err.println("Error: Unable to determine IP address");
            System.err.println("Details: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
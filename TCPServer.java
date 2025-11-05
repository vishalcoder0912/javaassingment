import java.io.*;
import java.net.*;

public class TCPServer {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(5000)) {
            System.out.println(" Server started. Waiting for client connection...");
            Socket socket = serverSocket.accept();
            System.out.println(" Client connected.\n");

            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

            String clientMessage = input.readLine();
            System.out.println("Client says: " + clientMessage);

            // Process (store/modify) the message
            String processedMessage = clientMessage.toUpperCase();

            // Here you could save the processedMessage to a file or database if needed.
            // Example: storing it temporarily in a variable for now.
            System.out.println("Stored message (processed): " + processedMessage);

            // Send response back to client
            output.println(processedMessage);

            socket.close();
            System.out.println("\n Connection closed. Server shutting down.");
        } catch (IOException e) {
            System.out.println(" Error: " + e.getMessage());
        }
    }
}

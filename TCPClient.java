import java.io.*;
import java.net.*;
import java.util.Scanner;

public class TCPClient {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 5000);
             BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
             Scanner sc = new Scanner(System.in)) {

            System.out.print(" Enter your message: ");
            String message = sc.nextLine();
            output.println(message);

            String response = input.readLine();
            System.out.println("💬 Received from server: " + response);

        } catch (IOException e) {
            System.out.println(" Error: " + e.getMessage());
        }
    }
}

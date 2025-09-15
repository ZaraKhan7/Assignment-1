import java.io.*;
import java.net.*;

public class TCPServer {
    public static void main(String[] args) throws IOException {
        
        ServerSocket serverSocket = new ServerSocket(9091);
        System.out.println("Server is running and waiting for clients...");

        while (true) {  
            Socket clientSocket = serverSocket.accept(); // Wait for a client
            System.out.println("Client connected!");

            // Create a new thread to handle this client
            ClientHandler handler = new ClientHandler(clientSocket);
            Thread t = new Thread(handler);
            t.start();

            try {
              
                t.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            System.out.println("Client disconnected, waiting for next client...");
        }
    }
}

// ClientHandler class handles communication with a single client
class ClientHandler implements Runnable {
    private Socket clientSocket;

    public ClientHandler(Socket socket) {
        this.clientSocket = socket;
    }

    @Override
    public void run() {
        try (
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)
        ) {
            String message;
            while ((message = in.readLine()) != null) {  
                System.out.println("Client says: " + message);

            
                out.println("Server received: " + message);

              
            }
        } catch (IOException e) {
            System.out.println("Connection error: " + e.getMessage());
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            System.out.println("Client connection closed.");
        }
    }
}

import java.io.IOException;
import java.net.Socket;
import java.net.InetSocketAddress;

public class PortScanner {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Usage: java PortScanner <host> <maxPort>");
            return;
        }
        
        String host = args[0];
        int maxPort;
        
        try {
            maxPort = Integer.parseInt(args[1]);
        } catch (NumberFormatException e) {
            System.out.println("Invalid maxPort value. Please enter a number.");
            return;
        }
        
        System.out.println("Scanning host: " + host);
        
        for (int port = 1; port <= maxPort; port++) {
            try (Socket socket = new Socket()) {
                socket.connect(new InetSocketAddress(host, port), 200);
                System.out.println("Port " + port + " is open.");
            } catch (IOException ignored) {
                // Port is closed or unreachable
            }
        }
        
        System.out.println("Scanning completed.");
    }
}

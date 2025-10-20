package ServeurMultiThreadPackage;
import java.io.*;
import java.net.*;
import java.util.concurrent.atomic.AtomicInteger;
public class ServeurMultiThread {
    public static void main(String[] args) {
        int port = 1234;
        AtomicInteger compteurClients = new AtomicInteger(0);

        try (ServerSocket serveurSocket = new ServerSocket(port)) {
            System.out.println("Serveur démarré sur le port " + port + " ...");

            while (true) {
                Socket socketClient = serveurSocket.accept();
                int numeroClient = compteurClients.incrementAndGet();

                System.out.println("Nouveau client connecté : " 
                                   + socketClient.getRemoteSocketAddress()
                                   + " (Client n°" + numeroClient + ")");

                Thread t = new Thread(new ClientHandler(socketClient, numeroClient));
                t.start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

class ClientHandler implements Runnable {
    private Socket socket;
    private int numeroClient;

    public ClientHandler(Socket socket, int numeroClient) {
        this.socket = socket;
        this.numeroClient = numeroClient;
    }
    public void run() {
        try (
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        ) {
          
            out.println("Bienvenue ! Vous êtes le client n°" + numeroClient);

            String message;
            while ((message = in.readLine()) != null) {
                System.out.println("Client " + numeroClient + " dit : " + message);
                out.println("Serveur : message reçu (" + message + ")");
            }
        } catch (IOException e) {
            System.out.println("Client " + numeroClient + " déconnecté.");
        }
    }
}

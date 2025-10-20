package ClientHandlerPackage;
import java.io.*;
import java.net.*;
public class ClientHandler {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 1234;

        try (Socket socket = new Socket(host, port);
             BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

            System.out.println("Connecté au serveur !");
            System.out.println("Message du serveur : " + in.readLine());

            String message;
            while (true) {
                System.out.print("Vous : ");
                message = input.readLine();
                out.println(message);

                if (message.equalsIgnoreCase("exit"))
                    break;

                System.out.println(in.readLine());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

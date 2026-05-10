import java.net.*;
import java.io.*;

public class Server {

    public static void main(String[] args) {

        try {
            ServerSocket server = new ServerSocket(3300);
            System.out.println("Server started...");
            System.out.println("Waiting for client...");

            Socket socket = server.accept();
            System.out.println("Client connected!");

            DataInputStream in = new DataInputStream(
                    new BufferedInputStream(socket.getInputStream()));

            String line = "";

            while (!line.equals("Over")) {
                line = in.readUTF();
                System.out.println("Client: " + line);
            }

            System.out.println("Closing connection...");

            socket.close();
            in.close();
            server.close();

        } catch (IOException e) {
            System.out.println(e);
        }
    }
}

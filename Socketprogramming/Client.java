import java.net.*;
import java.io.*;

public class Client {

    public static void main(String[] args) {

        try {
            Socket socket = new Socket("127.0.0.1", 3300);
            System.out.println("Connected to server");

            BufferedReader input = new BufferedReader(
                    new InputStreamReader(System.in));

            DataOutputStream out = new DataOutputStream(
                    socket.getOutputStream());

            String line = "";

            while (!line.equals("Over")) {
                line = input.readLine();
                out.writeUTF(line);
            }

            input.close();
            out.close();
            socket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}



















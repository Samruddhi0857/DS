import com.sun.net.httpserver.*;
import java.io.*;
import java.net.*;

public class webservice {
    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(new InetSocketAddress(8000), 0);

        server.createContext("/add", exchange -> {

            String query = exchange.getRequestURI().getQuery(); // a=5&b=3
            String[] p = query.split("&");

            int a = Integer.parseInt(p[0].split("=")[1]);
            int b = Integer.parseInt(p[1].split("=")[1]);

            String response = "Result = " + (a + b);

            exchange.sendResponseHeaders(200, response.length());
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        });

        server.start();
        System.out.println("Server running at http://localhost:8000/add?a=5&b=3");
    }
}


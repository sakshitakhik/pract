//practical 7
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class Server1 {

    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(new InetSocketAddress(8000), 0);

        server.createContext("/hello", new HelloHandler());
        server.setExecutor(null);

        System.out.println("Server started at http://localhost:8000/hello");
        server.start();
    }

    static class HelloHandler implements HttpHandler {

        public void handle(HttpExchange exchange) throws IOException {

            String response = "Hello from Web Service!";

            exchange.sendResponseHeaders(200, response.length());

            OutputStream os = exchange.getResponseBody();

            os.write(response.getBytes());

            os.close();
        }
    }
}



//practical 7
import java.io.*;
import java.net.*;

public class Client1 {

    public static void main(String[] args) {

        try {

            URL url = new URL("http://localhost:8000/hello");

            HttpURLConnection con =
                    (HttpURLConnection) url.openConnection();

            con.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(con.getInputStream()));

            String inputLine;

            StringBuilder response = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {

                response.append(inputLine);
            }

            in.close();

            System.out.println("Response from server: "
                    + response.toString());

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
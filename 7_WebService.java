import com.sun.net.httpserver.*;
import java.io.*;
import java.net.*;

public class WebService {

    public static void main(String[] args) throws Exception {

        HttpServer server =
                HttpServer.create(
                        new InetSocketAddress(9090), 0);

        server.createContext("/", exchange -> {

            String query =
                    exchange.getRequestURI().getQuery();

            int a = 0, b = 0;

            String operation = "";

            if(query != null) {

                String[] params = query.split("&");

                a = Integer.parseInt(
                        params[0].split("=")[1]);

                b = Integer.parseInt(
                        params[1].split("=")[1]);

                operation =
                        params[2].split("=")[1];
            }

            int result = 0;

            switch(operation) {

                case "add":
                    result = a + b;
                    break;

                case "sub":
                    result = a - b;
                    break;

                case "mul":
                    result = a * b;
                    break;

                case "div":
                    result = a / b;
                    break;
            }

            String response =
                    "<html>"
                    + "<head>"
                    + "<title>Web Service</title>"
                    + "</head>"

                    + "<body style='font-family:Arial;"
                    + "background:#222;color:white;"
                    + "padding:30px;'>"

                    + "<h1>Distributed Systems Web Service</h1>"

                    + "<h2>Operation: "
                    + operation.toUpperCase()
                    + "</h2>"

                    + "<h2>Input A = "
                    + a
                    + "</h2>"

                    + "<h2>Input B = "
                    + b
                    + "</h2>"

                    + "<h1>Result = "
                    + result
                    + "</h1>"

                    + "</body></html>";

            exchange.sendResponseHeaders(
                    200,
                    response.length());

            OutputStream os =
                    exchange.getResponseBody();

            os.write(response.getBytes());

            os.close();
        });

        server.start();

        System.out.println(
                "Web Service Started at Port 9090");
    }
}
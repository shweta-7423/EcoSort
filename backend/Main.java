import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {

    private static final WasteService service = new WasteService();

    public static void main(String[] args) throws IOException {

        // Support local and online hosting
        String portValue = System.getenv("PORT");

        int port = portValue != null
            ? Integer.parseInt(portValue) : 8080;

        HttpServer server = HttpServer.create(
            new InetSocketAddress("0.0.0.0", port), 0);

        // API endpoint
        server.createContext("/api/search", Main::searchItem);

        // Serve frontend files
        server.createContext("/", Main::serveFrontend);

        server.start();

        System.out.println(
            "EcoSort server running at http://localhost:" + port);
    }


    // Serve HTML, CSS and JavaScript files

    private static void serveFrontend(HttpExchange exchange)
            throws IOException {

        String requestPath = exchange.getRequestURI().getPath();

        String fileName;
        String contentType;

        switch (requestPath) {

            case "/":
            case "/index.html":
                fileName = "index.html";
                contentType = "text/html; charset=UTF-8";
                break;

            case "/style.css":
                fileName = "style.css";
                contentType = "text/css; charset=UTF-8";
                break;

            case "/script.js":
                fileName = "script.js";
                contentType = "application/javascript; charset=UTF-8";
                break;

            default:
                send(exchange, 404, "File not found");
                return;
        }

        Path file = Paths.get("frontend", fileName);

        // Support running from the backend folder
        if (!Files.exists(file)) {
            file = Paths.get("..", "frontend", fileName);
        }

        if (!Files.exists(file)) {
            send(exchange, 404, "File not found");
            return;
        }

        byte[] content = Files.readAllBytes(file);

        exchange.getResponseHeaders().set(
            "Content-Type", contentType);

        exchange.sendResponseHeaders(200, content.length);
        exchange.getResponseBody().write(content);
        exchange.close();
    }


    // Search waste items

    private static void searchItem(HttpExchange exchange)
            throws IOException {

        exchange.getResponseHeaders().add(
            "Access-Control-Allow-Origin", "*");

        exchange.getResponseHeaders().add(
            "Content-Type", "application/json; charset=UTF-8");

        if (!exchange.getRequestMethod().equalsIgnoreCase("GET")) {

            send(exchange, 405,
                "{\"error\":\"Method not allowed\"}");

            return;
        }

        String query = "";

        String raw = exchange.getRequestURI().getRawQuery();

        if (raw != null) {

            for (String part : raw.split("&")) {

                String[] pair = part.split("=", 2);

                if (pair.length == 2 && pair[0].equals("item")) {

                    query = URLDecoder.decode(
                        pair[1], StandardCharsets.UTF_8);
                }
            }
        }

        if (query.trim().isEmpty()) {

            send(exchange, 400,
                "{\"error\":\"Enter an item name\"}");

            return;
        }

        WasteItem item = service.search(query);

        if (item == null) {

            send(exchange, 404,
                "{\"error\":\"Item not found\"}");

            return;
        }

        // Convert result into JSON

        String json = "{"
            + "\"name\":\"" + escape(item.getName()) + "\","
            + "\"category\":\"" + escape(item.getCategory()) + "\","
            + "\"recyclable\":" + item.isRecyclable() + ","
            + "\"instruction\":\"" + escape(item.getInstruction()) + "\""
            + "}";

        send(exchange, 200, json);
    }


    // Handle special characters

    private static String escape(String value) {

        return value.replace("\\", "\\\\")
                    .replace("\"", "\\\"")
                    .replace("\n", " ");
    }


    // Send HTTP response

    private static void send(HttpExchange exchange,
                             int status,
                             String response) throws IOException {

        byte[] bytes = response.getBytes(StandardCharsets.UTF_8);

        exchange.sendResponseHeaders(status, bytes.length);
        exchange.getResponseBody().write(bytes);
        exchange.close();
    }
}
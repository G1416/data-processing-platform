import com.sun.net.httpserver.HttpServer;
import controller.DataController;
import java.net.InetSocketAddress;

public class Main {
    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/process", new DataController());
        server.setExecutor(null);
        server.start();

        System.out.println("Server started at http://localhost:8080/process");
    }
}

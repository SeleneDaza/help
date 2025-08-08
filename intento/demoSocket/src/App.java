import co.edu.uptc.models.Server;

public class App {
    public static void main(String[] args) throws Exception {
        Server server = new Server(5000);
        server.start();
    }
}

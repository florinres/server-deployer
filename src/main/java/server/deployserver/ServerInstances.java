package server.deployserver;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ServerInstances {
    public static List<Server> serverList = new ArrayList<>();
    
    public static void addServer(Server server) {
        if (serverList == null) {
            serverList = new ArrayList<>();
        }
        serverList.add(server);
        System.out.println("Server added: " + server.getName());
    }

    public static void createNewServer(Path path) {
       Server server = new Server(path);   
       serverList.add(server); 
    }
}

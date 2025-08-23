package server.deployserver;

import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Server implements Serializable{
    private String name;
    private Path baseDirectory;
    private String executablePath; //asadmin, standalone.sh, etc.
    private String deployablePath;
    private String deployableName;
    private ServerTypes type;

    public String getName() {return name;}
    public Path getBaseDirectory() {return baseDirectory;}
    public String getExecutablePath() {return executablePath;}
    public String getDeployablePath() {return deployablePath;}
    public String getDeployableName() {return deployableName;}
    public ServerTypes getType() {return type;}
    public void setName(String name) {this.name = name;}

    public Server(Path path){
        List<ServerTypes> guessByName = validatePath(path);
        baseDirectory = path;
        List<ServerTypes> guessByFiles = validatePath(path);
    }

    private List<ServerTypes> validatePath(Path path) {
        if (path == null || Files.isDirectory(path)) {
            throw new IllegalArgumentException("Invalid path provided: " + path);
        }
        ServerTypes[] serverTypes = ServerTypes.values();
        List<ServerTypes> foundTypes = new ArrayList<ServerTypes>(); 
        for (ServerTypes serverType : serverTypes) {
            if (path.getFileName().toString().toLowerCase().contains(serverType.toString())) {
                foundTypes.add(serverType);
            }
        }
        return foundTypes;
    }

    private List<ServerTypes> validateByFiles(Path path){
        //to be implemented
        return new ArrayList<ServerTypes>();
    }
}

package server.deployserver;

import java.util.ArrayList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioButton;
import javafx.scene.control.SplitMenuButton;
import javafx.scene.control.TextField;
import javafx.stage.DirectoryChooser;
import javafx.stage.FileChooser;

public class PrimaryController {
    @FXML Button selectPathToServer;
    @FXML TextField pathToServerTextBox;
    @FXML Button selectPathToDeployable;
    @FXML TextField pathToDeployableTextBox;
    @FXML RadioButton warRadioBt;
    @FXML RadioButton earRadioBt;
    @FXML RadioButton jarRadioBt;
    @FXML RadioButton rarRadioBt;
    @FXML SplitMenuButton serverTypesMenu;
    ArrayList<RadioButton> radioButtons;
    ResourceLoader utils = ResourceLoader.INSTANCE;

    @FXML
    public void initialize() {
        pathToServerTextBox.setText("");
        pathToDeployableTextBox.setText("");
        warRadioBt.setSelected(true);
        radioButtons = new ArrayList<>();
        radioButtons.add(warRadioBt);
        radioButtons.add(earRadioBt);
        radioButtons.add(jarRadioBt);
        radioButtons.add(rarRadioBt);
        addServers();
    }

    public void selectPathToServer() {
        DirectoryChooser directoryChooser = new DirectoryChooser();
        java.io.File selectedDirectory = directoryChooser.showDialog(selectPathToServer.getScene().getWindow());
        pathToServerTextBox.setText(selectedDirectory.toPath().toString());
        ServerInstances.createNewServer(selectedDirectory.toPath());
    }

    public void selectPathToDeployable() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("WAR files", "*.war"),
                new FileChooser.ExtensionFilter("EAR files", "*.ear"),
                new FileChooser.ExtensionFilter("JAR files", "*.jar"),
                new FileChooser.ExtensionFilter("RAR files", "*.rar")
        );
        java.io.File selectedFile = fileChooser.showOpenDialog(selectPathToDeployable.getScene().getWindow());
        pathToDeployableTextBox.setText(selectedFile.toPath().toString());
    }

    public void warRdBtPressed() {
        for (RadioButton rb : radioButtons) {
            if (rb != warRadioBt) {
                rb.setSelected(false);
            }
        }
    }

    public void earRdBtPressed() {
        for (RadioButton rb : radioButtons) {
            if (rb != earRadioBt) {
                rb.setSelected(false);
            }
        }
    }

    public void jarRdBtPressed() {
        for (RadioButton rb : radioButtons) {
            if (rb != jarRadioBt) {
                rb.setSelected(false);
            }
        }
    }

    public void rarRdBtPressed() {
        for (RadioButton rb : radioButtons) {
            if (rb != rarRadioBt) {
                rb.setSelected(false);
            }
        }
    }

    public void identifyServerType() {
        java.nio.file.Path path = java.nio.file.Path.of(pathToServerTextBox.getText());
        Server server = new Server(path);
        ServerInstances.serverList.add(server);
    }

    public void addServers() {
        ServerTypes[] serverTypes = ServerTypes.values();
        for (ServerTypes i : serverTypes) {
            MenuItem item = new MenuItem(i.getText());
            serverTypesMenu.getItems().add(item);
        }
    }
}

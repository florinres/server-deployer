package server.deployserver;

import java.util.ArrayList;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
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
    ArrayList<RadioButton> radioButtons;

    @FXML
    public void initialize() {
        System.out.println("PrimaryController initialized");
        pathToServerTextBox.setText("Default server path");
        pathToDeployableTextBox.setText("Default deployable path");
        warRadioBt.setSelected(true);
        radioButtons = new ArrayList<>();
        radioButtons.add(warRadioBt);
        radioButtons.add(earRadioBt);
        radioButtons.add(jarRadioBt);
        radioButtons.add(rarRadioBt);
    }

    public void selectPathToServer() {
        System.out.println("Select Path to Server button clicked");
        DirectoryChooser directoryChooser = new DirectoryChooser();
        directoryChooser.setTitle("Select Path to Server");
        java.io.File selectedDirectory = directoryChooser.showDialog(selectPathToServer.getScene().getWindow());
        if (selectedDirectory != null) {
            System.out.println("Selected directory: " + selectedDirectory.getAbsolutePath());
        } else {
            System.out.println("No directory selected");
        }
        pathToServerTextBox.setText(selectedDirectory.toPath().toString());
        Server server = new Server();
        server.run();
    }

    public void selectPathToDeployable() {
        System.out.println("Select Path to Deployable button clicked");
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Path to Deployable");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("WAR files", "*.war"),
                new FileChooser.ExtensionFilter("EAR files", "*.ear"),
                new FileChooser.ExtensionFilter("JAR files", "*.jar"),
                new FileChooser.ExtensionFilter("RAR files", "*.rar")
        );
        java.io.File selectedFile = fileChooser.showOpenDialog(selectPathToDeployable.getScene().getWindow());
        if (selectedFile != null) {
            System.out.println("Selected file: " + selectedFile.getAbsolutePath());
        } else {
            System.out.println("No file selected");
        }
        pathToDeployableTextBox.setText(selectedFile.toPath().toString());
    }

    public void warRdBtPressed() {
        System.out.println("WAR Radio Button pressed");
        for (RadioButton rb : radioButtons) {
            if (rb != warRadioBt) {
                rb.setSelected(false);
            }
        }
    }

    public void earRdBtPressed() {
        System.out.println("EAR Radio Button pressed");
        for (RadioButton rb : radioButtons) {
            if (rb != earRadioBt) {
                rb.setSelected(false);
            }
        }
    }

    public void jarRdBtPressed() {
        System.out.println("JAR Radio Button pressed");
        for (RadioButton rb : radioButtons) {
            if (rb != jarRadioBt) {
                rb.setSelected(false);
            }
        }
    }

    public void rarRdBtPressed() {
        System.out.println("RAR Radio Button pressed");
        for (RadioButton rb : radioButtons) {
            if (rb != rarRadioBt) {
                rb.setSelected(false);
            }
        }
    }

    public void identifyServerType() {
        System.out.println("Identifying server type...");
        
    }
}

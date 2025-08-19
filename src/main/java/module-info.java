module server.deployserver {
    requires javafx.controls;
    requires javafx.fxml;

    opens server.deployserver to javafx.fxml;
    exports server.deployserver;
}

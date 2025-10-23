module org.example.sistemawisp {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.dlsc.formsfx;
    requires java.sql;
    requires java.desktop;

    opens org.example.sistemawisp to javafx.fxml;
    exports org.example.sistemawisp;
    exports org.example.sistemawisp.model;
    opens org.example.sistemawisp.model to javafx.fxml;
    exports org.example.sistemawisp.controller;
    opens org.example.sistemawisp.controller to javafx.fxml;
}
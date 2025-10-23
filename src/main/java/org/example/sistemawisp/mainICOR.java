package org.example.sistemawisp;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

public class mainICOR extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Image icon = new Image("C:\\Users\\Shivva266\\IdeaProjects\\sistemaWisp\\src\\main\\resources\\org\\example\\sistemawisp\\assets\\ico-rLogo.png");
        stage.getIcons().add(icon);
        FXMLLoader fxmlLoader = new FXMLLoader(mainICOR.class.getResource("mainIco-r.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1200, 800);
        stage.setTitle("ICO-R system");
        stage.setScene(scene);

        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}

package at.fhtw.raildisplay;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class RailDisplayApplication extends Application {

    @Override
    public void start(Stage stage) {
        Label label = new Label("RailDisplay funktioniert!");

        Scene scene = new Scene(label, 800, 450);

        stage.setTitle("RailDisplay");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
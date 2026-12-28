package at.fhtw.raildisplay.management;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class ManagementTestApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        URL resource = getClass().getResource(
                "/at/fhtw/raildisplay/management.fxml");

        if (resource == null) {
            throw new IOException("management.fxml not found");
        }

        Parent root = FXMLLoader.load(resource);

        Scene scene = new Scene(root, 800, 600);

        stage.setTitle("RailDisplay - Verwaltung");
        stage.setScene(scene);
        stage.show();
    }
}
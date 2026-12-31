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

        // Adresse der FXML-Datei ermitteln
        URL resource = getClass().getResource(
                "/at/fhtw/raildisplay/management.fxml");

        // Prüfen, ob die Datei gefunden wurde
        if (resource == null) {
            throw new IOException("management.fxml not found");
        }

        // Oberfläche aus der FXML-Datei erzeugen
        Parent root = FXMLLoader.load(resource);

        // Szene erzeugen
        Scene scene = new Scene(root, 800, 600);

        // Fenstertitel festlegen
        stage.setTitle("RailDisplay - Verwaltung");

        // Inhalt dem Fenster zuweisen
        stage.setScene(scene);

        // Fenster sichtbar machen
        stage.show();
    }
}
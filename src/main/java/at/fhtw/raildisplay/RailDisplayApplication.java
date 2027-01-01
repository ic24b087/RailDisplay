package at.fhtw.raildisplay;

import at.fhtw.raildisplay.management.ContentManager;
import at.fhtw.raildisplay.management.ManagementController;
import at.fhtw.raildisplay.network.DisplayServer;
import at.fhtw.raildisplay.persistence.FileManager;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class RailDisplayApplication extends Application {

    private final ContentManager manager = new ContentManager();
    private final FileManager fileManager = new FileManager();

    private void loadContents() {
        try {
            manager.setContents(fileManager.load());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void init() {
        loadContents();
    }


    private void saveContents() {
        try {
            fileManager.save(manager.getContents());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void stop() {
        saveContents();
    }

    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource(
                        "/at/fhtw/raildisplay/management.fxml"));

        Parent root = loader.load();

        ManagementController controller = loader.getController();
        controller.setContentManager(manager);

        DisplayServer server = new DisplayServer();

        server.updateContents(manager.getContents());

        controller.setOnContentsChanged(() -> {
            server.updateContents(manager.getContents());
        });

        Thread serverThread = new Thread(() -> {
            try {
                server.sendContents();
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        serverThread.setDaemon(true);
        serverThread.start();

        Scene scene = new Scene(root, 800, 600);

        stage.setTitle("RailDisplay - Verwaltung");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
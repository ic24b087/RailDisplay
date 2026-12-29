package at.fhtw.raildisplay.display;

import at.fhtw.raildisplay.model.DisplayContent;
import at.fhtw.raildisplay.network.DisplayClient;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.List;

public class RemoteDisplayApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        URL resource = getClass().getResource(
                "/at/fhtw/raildisplay/remote-display.fxml");

        if (resource == null) {
            throw new IOException("remote-display.fxml not found");
        }

        FXMLLoader loader = new FXMLLoader(resource);
        Parent root = loader.load();

        RemoteDisplayController controller = loader.getController();

        Scene scene = new Scene(root);

        stage.setTitle("RailDisplay - Abfahrtstafel");
        stage.setScene(scene);
        stage.show();

        Runnable runnable = () -> {

            DisplayClient client = new DisplayClient();

            while (true) {

                try {
                    List<DisplayContent> contents =
                            client.receiveContents("localhost");

                    Platform.runLater(() -> {
                        controller.showContents(contents);
                    });

                } catch (IOException e) {
                    System.err.println(e.getMessage());
                }

                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    return;
                }
            }
        };

        Thread thread = new Thread(runnable);
        thread.setDaemon(true);
        thread.start();



    }









}
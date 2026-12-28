package at.fhtw.raildisplay.network;

import at.fhtw.raildisplay.management.ContentManager;
import at.fhtw.raildisplay.model.DisplayContent;
import at.fhtw.raildisplay.model.PassengerInformation;
import at.fhtw.raildisplay.model.TrainConnection;
import at.fhtw.raildisplay.util.ContentConverter;

import java.io.IOException;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.LocalTime;
import java.util.List;

public class DisplayServer {


    private volatile String message = "";

    public void updateContents(List<DisplayContent> contents) {
        message = serializeContents(contents);
    }

    public void sendContents() throws IOException {

        try (ServerSocket server = new ServerSocket(4711)) {

            while (true) {

                try (Socket client = server.accept();
                     OutputStream out = client.getOutputStream()) {

                    out.write(message.getBytes());
                }
            }
        }
    }


    private String serializeContents(List<DisplayContent> contents) {

        String message = "";

        for (DisplayContent content : contents) {
            message = message + ContentConverter.serialize(content) + "\n";
        }

        return message;
    }


    public static void main(String[] args) {
        DisplayServer server = new DisplayServer();
        ContentManager contentManager = new ContentManager();

        contentManager.getContents().add(new TrainConnection("RJ 560", "Wien",
                LocalTime.of(14, 30), "3"));

        contentManager.getContents().add(new TrainConnection("ICE 92", "Linz",
                LocalTime.of(15, 45), "2"));

        contentManager.getContents().add(new PassengerInformation("Test"));

        try {
            server.updateContents(contentManager.getContents());


            System.out.println("Waiting for client...");
            server.sendContents();

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
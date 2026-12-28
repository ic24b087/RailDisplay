package at.fhtw.raildisplay.network;

import at.fhtw.raildisplay.model.DisplayContent;
import at.fhtw.raildisplay.util.ContentConverter;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class DisplayClient {



    public List<DisplayContent> receiveContents(String host) throws IOException {

        List<DisplayContent> contents = new ArrayList<>();

        try (Socket client = new Socket(host, 4711);
             InputStreamReader reader = new InputStreamReader(client.getInputStream());
             BufferedReader bufferReader = new BufferedReader(reader)) {

            String line;

            while ((line = bufferReader.readLine()) != null) {
                contents.add(ContentConverter.deserialize(line));
            }
        }

        return contents;
    }



    public static void main(String[] args) {
        DisplayClient client = new DisplayClient();

        try {
            List<DisplayContent> contents = client.receiveContents("localhost");

            for (DisplayContent content : contents) {
                System.out.println(content.getDisplay());
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }



}
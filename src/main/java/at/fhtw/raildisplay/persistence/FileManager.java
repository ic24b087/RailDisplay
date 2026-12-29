package at.fhtw.raildisplay.persistence;

import at.fhtw.raildisplay.model.DisplayContent;
import at.fhtw.raildisplay.util.ContentConverter;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    private final String fileName = "contents.csv";

    public void save(List<DisplayContent> contents) throws IOException {
        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(fileName, StandardCharsets.UTF_8))) {
            for (DisplayContent content : contents) {
                String line = ContentConverter.serialize(content);
                writer.write(line);
                writer.newLine();
            }
        }
    }

    public List<DisplayContent> load() throws IOException {
        List<DisplayContent> contents = new ArrayList<>();
        File file = new File(fileName);

        if (Files.notExists(file.toPath())) {
            return contents;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file, StandardCharsets.UTF_8))) {
            String line;

            while ((line = reader.readLine()) != null) {
                DisplayContent content = ContentConverter.deserialize(line);
                contents.add(content);
            }
        }

        return contents;
    }
}
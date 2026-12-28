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
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    private final String fileName = "contents.csv";

    public void save(List<DisplayContent> contents) throws IOException {

        // TODO: Datei mit FileWriter und BufferedWriter öffnen.
        // UTF-8 und Try-with-Resources verwenden.
        // Bestehende Datei überschreiben, nicht anhängen.

        // TODO: Über contents mit einer for-each-Schleife iterieren.
        // Jedes Objekt mit ContentConverter.serialize(content)
        // in einen String umwandeln.

        // TODO: Jeden String in eine eigene Zeile schreiben.

        throw new UnsupportedOperationException("Speichern noch offen");
    }

    public List<DisplayContent> load() throws IOException {

        // TODO: Eine neue ArrayList<DisplayContent> erstellen.

        // TODO: Falls die Datei beim ersten Start nicht existiert,
        // eine leere Liste zurückgeben.

        // TODO: Datei mit FileReader und BufferedReader öffnen.
        // UTF-8 und Try-with-Resources verwenden.

        // TODO: Datei mit readLine() zeilenweise einlesen.

        // TODO: Jede Zeile mit ContentConverter.deserialize(line)
        // in ein DisplayContent-Objekt umwandeln.

        // TODO: Die Objekte zur Liste hinzufügen.

        // TODO: Die fertige Liste zurückgeben.
        // Andere Lese- und Formatfehler nicht ignorieren.

        throw new UnsupportedOperationException("Laden noch offen");
    }
}

package at.fhtw.raildisplay.management;

import at.fhtw.raildisplay.model.DisplayContent;
import at.fhtw.raildisplay.model.TrainConnection;
import at.fhtw.raildisplay.model.PassengerInformation;
import at.fhtw.raildisplay.util.ContentConverter;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;


public class ManagementController {

    private ContentManager manager = new ContentManager();

    private Runnable onContentsChanged = () -> {};

    private final ObservableList<TrainConnection> trains =
            FXCollections.observableArrayList();

    private final ObservableList<PassengerInformation> information =
            FXCollections.observableArrayList();

    @FXML
    private TextField trainNumberField;

    @FXML
    private TextField destinationField;

    @FXML
    private TextField departureTimeField;

    @FXML
    private TextField plattformField;

    @FXML
    private TextField messageField;


    @FXML
    private Label errorLabel;


    @FXML
    private ListView<TrainConnection> trainList;

    @FXML
    private ListView<PassengerInformation> informationList;

    @FXML
    private void initialize() {
        trainList.setItems(trains);
        informationList.setItems(information);
    }

    public void setContentManager(ContentManager manager) {
        this.manager = manager;
        refreshContents();
    }

    public void setOnContentsChanged(Runnable onContentsChanged) {
        this.onContentsChanged = onContentsChanged;
    }

    @FXML
    private void addTrain() {

        // Eingabefelder auslesen
        String trainNumber = trainNumberField.getText().trim();
        String destination = destinationField.getText().trim();
        String time = departureTimeField.getText().trim();
        String plattform = plattformField.getText().trim();

        // Prüfen, ob alle Felder ausgefüllt sind
        if (!trainNumber.isEmpty() && !destination.isEmpty()
                && !time.isEmpty() && !plattform.isEmpty()) {

            try {
                ContentConverter.validateField(trainNumber);
                ContentConverter.validateField(destination);
                ContentConverter.validateField(plattform);

                // Text in eine Uhrzeit umwandeln
                LocalTime departureTime = LocalTime.parse(time);

                // Neue Zugverbindung erstellen
                TrainConnection train = new TrainConnection(
                        trainNumber, destination, departureTime, plattform);

                // Zugverbindung hinzufügen
                manager.addContent(train);
                contentsChanged();

                // Eingabefelder leeren
                trainNumberField.clear();
                destinationField.clear();
                departureTimeField.clear();
                plattformField.clear();

            } catch (DateTimeParseException e) {
                errorLabel.setText("Ungültige Uhrzeit! Bitte HH:mm eingeben.");
            } catch (IllegalArgumentException e) {
                errorLabel.setText("Semikolons und Zeilenumbrüche sind nicht erlaubt.");
            }
        } else {
            errorLabel.setText("Bitte alle Zugfelder ausfüllen.");
        }
    }

    @FXML
    private void editTrain() {

        // Ausgewählten Zug ermitteln
        TrainConnection train =
                trainList.getSelectionModel().getSelectedItem();

        // Eingabefelder auslesen
        String trainNumber = trainNumberField.getText().trim();
        String destination = destinationField.getText().trim();
        String time = departureTimeField.getText().trim();
        String plattform = plattformField.getText().trim();

        // Auswahl und Eingaben überprüfen
        if (train != null && !trainNumber.isEmpty()
                && !destination.isEmpty() && !time.isEmpty()
                && !plattform.isEmpty()) {

            try {
                ContentConverter.validateField(trainNumber);
                ContentConverter.validateField(destination);
                ContentConverter.validateField(plattform);

                // Text in eine Uhrzeit umwandeln
                LocalTime departureTime = LocalTime.parse(time);

                // Bestehende Zugverbindung verändern
                train.setTrainNumber(trainNumber);
                train.setDestination(destination);
                train.setDepartureTime(departureTime);
                train.setPlattform(plattform);

                // Anzeige aktualisieren
                contentsChanged();

                // Eingabefelder leeren
                trainNumberField.clear();
                destinationField.clear();
                departureTimeField.clear();
                plattformField.clear();

            } catch (DateTimeParseException e) {
                errorLabel.setText("Ungültige Uhrzeit! Bitte HH:mm eingeben.");
            } catch (IllegalArgumentException e) {
                errorLabel.setText("Semikolons und Zeilenumbrüche sind nicht erlaubt.");
            }
        } else if (train == null) {
            errorLabel.setText("Bitte einen Zug auswählen.");
        } else {
            errorLabel.setText("Bitte alle Zugfelder ausfüllen.");
        }
    }

    @FXML
    private void removeTrain() {

        // Ausgewählten Zug ermitteln
        TrainConnection train =
                trainList.getSelectionModel().getSelectedItem();

        // Prüfen, ob ein Zug ausgewählt wurde
        if (train != null) {

            // Zug aus der gemeinsamen Liste entfernen
            manager.removeContent(train);

            // Anzeige aktualisieren
            contentsChanged();

            // Eingabefelder leeren
            trainNumberField.clear();
            destinationField.clear();
            departureTimeField.clear();
            plattformField.clear();
        } else {
            errorLabel.setText("Bitte einen Zug auswählen.");
        }
    }

    @FXML
    private void addInformation() {

        // Hinweis aus dem Eingabefeld auslesen
        String message = messageField.getText().trim();

        // Leere Eingabe verhindern
        if (message.isEmpty()) {
            errorLabel.setText("Bitte einen Hinweis eingeben.");
            return;
        }

        try {
            ContentConverter.validateField(message);

            // Neues Objekt erstellen
            PassengerInformation info = new PassengerInformation(message);

            // Hinweis zur Liste hinzufügen
            manager.addContent(info);

            // Anzeige aktualisieren
            contentsChanged();

            // Eingabefeld leeren
            messageField.clear();

        } catch (IllegalArgumentException e) {
            errorLabel.setText("Semikolons und Zeilenumbrüche sind nicht erlaubt.");
        }
    }

    @FXML
    private void editInformation() {

        // Ausgewählten Hinweis ermitteln
        PassengerInformation info =
                informationList.getSelectionModel().getSelectedItem();

        // Text aus dem Eingabefeld auslesen
        String message = messageField.getText().trim();

        // Auswahl und Eingabe überprüfen
        if (info != null && !message.isEmpty()) {

            try {
                ContentConverter.validateField(message);

                // Bestehenden Hinweis verändern
                info.setMessage(message);

                // Anzeige aktualisieren
                contentsChanged();

                // Eingabefeld leeren
                messageField.clear();

            } catch (IllegalArgumentException e) {
                errorLabel.setText("Semikolons und Zeilenumbrüche sind nicht erlaubt.");
            }

        } else if (info == null) {
            errorLabel.setText("Bitte einen Hinweis auswählen.");
        } else {
            errorLabel.setText("Bitte einen Hinweis eingeben.");
        }
    }

    @FXML
    private void removeInformation() {

        // Ausgewählten Hinweis ermitteln
        PassengerInformation info =
                informationList.getSelectionModel().getSelectedItem();

        // Prüfen, ob ein Hinweis ausgewählt wurde
        if (info != null) {

            // Hinweis aus der gemeinsamen Liste entfernen
            manager.removeContent(info);

            // Anzeige aktualisieren
            contentsChanged();

            // Eingabefeld leeren
            messageField.clear();
        } else {
            errorLabel.setText("Bitte einen Hinweis auswählen.");
        }
    }

    @FXML
    private void selectTrain() {

        // Ausgewählten Zug ermitteln
        TrainConnection train =
                trainList.getSelectionModel().getSelectedItem();

        // Prüfen, ob ein Zug ausgewählt wurde
        if (train != null) {

            // Eingabefelder mit den Zugdaten befüllen
            trainNumberField.setText(train.getTrainNumber());
            destinationField.setText(train.getDestination());
            departureTimeField.setText(train.getDepartureTime().toString());
            plattformField.setText(train.getPlattform());
        }
    }

    @FXML
    private void selectInformation() {

            // Ausgewählten Hinweis ermitteln
            PassengerInformation info =
                    informationList.getSelectionModel().getSelectedItem();

            // Prüfen, ob ein Hinweis ausgewählt wurde
            if (info != null) {

                // Hinweis im Eingabefeld anzeigen
                messageField.setText(info.getMessage());

        }
    }

    public void refreshContents() {

        trains.clear();
        information.clear();

        for (DisplayContent content : manager.getContents()) {

            if (content instanceof TrainConnection) {
                trains.add((TrainConnection) content);
            }

            if (content instanceof PassengerInformation) {
                information.add((PassengerInformation) content);
            }
        }
    }

    private void contentsChanged() {
        errorLabel.setText("");
        refreshContents();
        onContentsChanged.run();
    }
}
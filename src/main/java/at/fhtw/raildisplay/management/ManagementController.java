package at.fhtw.raildisplay.management;

import at.fhtw.raildisplay.model.DisplayContent;
import at.fhtw.raildisplay.model.TrainConnection;
import at.fhtw.raildisplay.model.PassengerInformation;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.time.LocalTime;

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
        // TODO: Textfelder mit getText() auslesen.
        // Abfahrtszeit mit LocalTime.parse() umwandeln.
        // TrainConnection erstellen.
        // manager.addContent(train) verwenden.
        // Ungültige Eingaben behandeln.
        // contentsChanged() aufrufen.
    }

    @FXML
    private void editTrain() {
        // TODO: Ausgewählten Zug ermitteln.
        // Vorhandene Setter verwenden.
        // Ungültige Eingaben behandeln.
        // contentsChanged() aufrufen.
    }

    @FXML
    private void removeTrain() {
        // TODO: Ausgewählten Zug ermitteln.
        // manager.removeContent(train) verwenden.
        // contentsChanged() aufrufen.
    }

    @FXML
    private void addInformation() {
        // TODO: messageField auslesen.
        // PassengerInformation erstellen.
        // manager.addContent(info) verwenden.
        // contentsChanged() aufrufen.
    }

    @FXML
    private void editInformation() {
        // TODO: Ausgewählten Hinweis ermitteln.
        // setMessage() verwenden.
        // contentsChanged() aufrufen.
    }

    @FXML
    private void removeInformation() {
        // TODO: Ausgewählten Hinweis ermitteln.
        // manager.removeContent(info) verwenden.
        // contentsChanged() aufrufen.
    }

    @FXML
    private void selectTrain() {
        // TODO: Ausgewählten Zug ermitteln.
        // Eingabefelder über Getter und setText() befüllen.
    }

    @FXML
    private void selectInformation() {
        // TODO: Ausgewählten Hinweis ermitteln.
        // messageField mit getMessage() befüllen.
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
        refreshContents();
        onContentsChanged.run();
    }
}
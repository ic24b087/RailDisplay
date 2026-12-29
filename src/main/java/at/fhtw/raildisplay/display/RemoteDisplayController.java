package at.fhtw.raildisplay.display;

import at.fhtw.raildisplay.model.DisplayContent;
import at.fhtw.raildisplay.model.TrainConnection;
import at.fhtw.raildisplay.model.PassengerInformation;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalTime;
import java.util.List;

public class RemoteDisplayController {

    @FXML
    private TableView<TrainConnection> trainTable;

    @FXML
    private TableColumn<TrainConnection, String> trainNumberColumn;

    @FXML
    private TableColumn<TrainConnection, String> destinationColumn;

    @FXML
    private TableColumn<TrainConnection, LocalTime> departureTimeColumn;

    @FXML
    private TableColumn<TrainConnection, String> plattformColumn;

    @FXML
    private ListView<String> informationList;

    private final ObservableList<TrainConnection> trains =
            FXCollections.observableArrayList();

    private final ObservableList<String> information =
            FXCollections.observableArrayList();

    @FXML
    private void initialize() {

        trainNumberColumn.setCellValueFactory(
                new PropertyValueFactory<>("trainNumber"));

        destinationColumn.setCellValueFactory(
                new PropertyValueFactory<>("destination"));

        departureTimeColumn.setCellValueFactory(
                new PropertyValueFactory<>("departureTime"));

        plattformColumn.setCellValueFactory(
                new PropertyValueFactory<>("plattform"));

        trainTable.setItems(trains);
        trainTable.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);
        informationList.setItems(information);

        departureTimeColumn.setSortType(TableColumn.SortType.ASCENDING);
        trainTable.getSortOrder().setAll(List.of(departureTimeColumn));
    }

    public void showContents(List<DisplayContent> contents) {

        trains.clear();
        information.clear();

        for (DisplayContent content : contents) {

            if (content instanceof TrainConnection) {
                trains.add((TrainConnection) content);
            }

            if (content instanceof PassengerInformation) {
                information.add(content.toString());
            }
        }
        trainTable.sort();
    }
}
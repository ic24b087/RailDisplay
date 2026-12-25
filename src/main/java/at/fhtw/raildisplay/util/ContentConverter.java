package at.fhtw.raildisplay.util;

import at.fhtw.raildisplay.model.DisplayContent;
import at.fhtw.raildisplay.model.PassengerInformation;
import at.fhtw.raildisplay.model.TrainConnection;

import java.time.LocalTime;

public class ContentConverter {

    public static String serialize(DisplayContent content) {

        if (content instanceof TrainConnection) {
            TrainConnection train = (TrainConnection) content;

            validateField(train.getTrainNumber());
            validateField(train.getDestination());
            validateField(train.getPlattform());

            if (train.getDepartureTime() == null) {
                throw new IllegalArgumentException("Missing departure time");
            }


            return "TRAIN;" + train.getTrainNumber() + ";"
                    + train.getDestination() + ";"
                    + train.getDepartureTime() + ";"
                    + train.getPlattform();
        }


        if (content instanceof PassengerInformation) {
            PassengerInformation info = (PassengerInformation) content;

            validateField(info.getMessage());

            return "INFO;" + info.getMessage();
        }

        throw new IllegalArgumentException("Invalid content type");
    }


    public static DisplayContent deserialize(String line) {

        if (line == null || line.isEmpty()) {
            throw new IllegalArgumentException("Empty content");
        }

        String[] parts = line.split(";", -1);


        if (parts[0].equals("TRAIN") && parts.length == 5) {
            return new TrainConnection(
                    parts[1],
                    parts[2],
                    LocalTime.parse(parts[3]),
                    parts[4]);
        }

        if (parts[0].equals("INFO") && parts.length == 2) {
            return new PassengerInformation(parts[1]);
        }

        throw new IllegalArgumentException("Invalid content format");
    }

    private static void validateField(String field) {
        if (field == null || field.indexOf(";", 0) != -1
                || field.indexOf("\n", 0) != -1
                || field.indexOf("\r", 0) != -1) {
            throw new IllegalArgumentException("Invalid field content");
        }
    }
}

package at.fhtw.raildisplay.model;

import java.time.LocalTime;

public class TrainConnection extends DisplayContent {


    private String trainNumber;
    private String destination;
    private LocalTime departureTime;
    private String plattform;

    public TrainConnection(String trainNumber,
                           String destination,
                           LocalTime departureTime,
                           String plattform) {

        this.trainNumber = trainNumber;
        this.destination = destination;
        this.departureTime = departureTime;
        this.plattform = plattform;


    }

    public String getTrainNumber() {

        return trainNumber;

    }

    public String getDestination() {


        return destination;

    }

    public LocalTime getDepartureTime() {

        return departureTime;

    }

    public String getPlattform() {

        return plattform;

    }


    public void setTrainNumber(String trainNumber) {

        this.trainNumber = trainNumber;

    }

    public void setDestination(String destination) {

        this.destination = destination;


    }


    public void setDepartureTime(LocalTime departureTime) {

        this.departureTime = departureTime;


    }

    public void setPlattform(String plattform) {

        this.plattform = plattform;


    }


    @Override
    public String toString() {
        return trainNumber + " " + destination + " " + departureTime + " " + plattform;
    }
}



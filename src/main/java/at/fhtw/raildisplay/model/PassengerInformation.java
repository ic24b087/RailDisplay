package at.fhtw.raildisplay.model;

public class PassengerInformation extends DisplayContent {

    private String message;

    public PassengerInformation(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String getDisplay() {
        return message;
    }
}
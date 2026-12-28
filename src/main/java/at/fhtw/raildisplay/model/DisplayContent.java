package at.fhtw.raildisplay.model;

public abstract class DisplayContent {

    public abstract String getDisplay();

    @Override
    public String toString() {
        return getDisplay();
    }
}
package Mobility.errors;

public class StationFullException  extends RentalRejectedException {
    public StationFullException(String message) {
        super(message);
    }

}

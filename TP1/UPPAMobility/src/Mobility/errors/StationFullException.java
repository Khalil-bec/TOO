package Mobility.errors;

public class StationFullException  extends RentalRejectedException {
    public StationFullException(String message, Throwable cause) {
        super(message, cause);
    }

}

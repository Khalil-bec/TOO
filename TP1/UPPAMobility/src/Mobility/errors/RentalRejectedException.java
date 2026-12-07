package Mobility.errors;

public class RentalRejectedException extends IllegalArgumentException {
    public RentalRejectedException(String message , Throwable cause) {
        super(message, cause);
    }

}

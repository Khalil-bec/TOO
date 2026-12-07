package Mobility.errors;

public class RentalRejectedException extends RuntimeException {
    public RentalRejectedException(String message , Throwable cause) {
        super(message, cause);
    }

}

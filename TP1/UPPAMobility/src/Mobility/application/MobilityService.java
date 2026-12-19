package Mobility.application;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;

import Mobility.domain.Bike;
import Mobility.domain.Rental;
import Mobility.domain.Station;
import Mobility.domain.User;
import Mobility.errors.*;

public class MobilityService {
    private  List<Rental> rentals = new ArrayList<>();
    private EventLogger logger;
    private List<RentalObserver> observers = new ArrayList<>();

    public MobilityService() {};
    public MobilityService(EventLogger logger) {
        this.logger = logger;
    }

    public void addObserver(RentalObserver observer) {
        observers.add(observer);
    }

    private void notifyObserversOnRentalStart(Rental rental) {
        for (RentalObserver observer : observers) {
            try {
                observer.onstart(rental);
            } catch (Exception e) {
                System.err.println("Error notifying observer: " + e.getMessage());
            }
        }
    }

    private void notifyObserversOnRentalEnd(Rental rental) {
        for (RentalObserver observer : observers) {
            try {
                observer.onEnd(rental);
            } catch (Exception e) {
                System.err.println("Error notifying observer: " + e.getMessage());
            }
        }
    }

    private boolean isBikeInUse(Bike bike) {
        for (Rental rental : rentals) {
            if (rental.isActive() && rental.getBike().getId().equals(bike.getId())) {
                return true;
            }
        }
        return false;
    }

    private void validateREntal(User user, Bike bike, Station station, LocalDateTime starttime) {
       if (starttime == null || user == null || bike == null || station == null) {
            errLog("Operation failed: Invalid parameters");
            throw new IllegalArgumentException("Start time, user, bike, and station must not be null");
        }
        if (isBikeInUse(bike)) {
            errLog("Operation failed: Invalid parameters");
            throw new RentalRejectedException("Bike is already rented");
        }
        if ( !bike.canBeRented()){
            errLog("Operation failed: Invalid parameters");
            throw new RentalRejectedException ( " Bike cannot be rented " ) ;}

        if ( !station.containsBike(bike)){
            errLog("Operation failed: Invalid parameters");
            throw new IllegalArgumentException ("Bike does not belong to this station");}

    }

    public Rental rentbike(User user , Bike bike,Station station , LocalDateTime starttime){
        validateREntal(user, bike, station, starttime);
        try{
            station.removeBike(bike);
            bike.setAvailable(false);
            Rental rental = new Rental(user,bike,starttime);
            rentals.add(rental);
            infoLog("Rental accepted :" + bike.getId());
            notifyObserversOnRentalStart(rental);
            return rental;
        }catch (Exception e){
            errLog("Rental refused");
            throw new RentalProcessingException("Error processing rental", e);
        }
        
    
    }
    private void validateReturn(Rental rental, Station station, LocalDateTime returntime) {
        if (rental == null || station == null || returntime == null) {
            errLog("Operation failed: Invalid parameters");
            throw new IllegalArgumentException("Rental, station, and return time must not be null");
        }
        if (!rental.isActive() || !rentals.contains(rental)) {
            errLog("Operation failed: Invalid parameters");
            throw new RentalRejectedException("Rental is not active");
        }
        if (station.isFull()) {
            errLog("Operation failed: Invalid parameters");
            throw new StationFullException("Station is full");
        }
        if (returntime.isBefore(rental.getStartTime())) {
            errLog("Operation failed: Invalid parameters");
            throw new IllegalArgumentException("Return time cannot be before rental start time");
        }
    }
    
    public void returnBike(Rental rental, Station station, LocalDateTime returntime) {
        validateReturn(rental, station, returntime);
        try{
            station.addBike(rental.getBike());
            rental.finish(returntime);
            rental.getBike().setAvailable(true);
            notifyObserversOnRentalEnd(rental);
            infoLog("Rental finished :" + rental.getBike().getId());
        }catch (Exception e){
            errLog("Return Failed");
            throw new RentalProcessingException("Error processing return", e);
        }
        
    }
    public int getActiveRentalCount() {
        int count = 0;
        for (Rental rental : rentals) {
            if (rental.isActive()) {
                count++;
            }
        }
        return count;
    }

    private void infoLog(String message) {
        if (logger == null) return ;
        try {
            logger.logInfo(message);
        } catch (IOException e) {
            System.err.println("Failed to log info: " + e.getMessage());
        }
    }
    private void errLog(String message) {
        if (logger == null) return ;
        try {
            logger.logError(message);
        } catch (IOException e) {
            System.err.println("Failed to log error: " + e.getMessage());
        }
    }
}

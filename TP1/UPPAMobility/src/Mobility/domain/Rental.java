package Mobility.domain;
import java.time.LocalDateTime;
import java.time.Duration;
public class Rental {
    private User user;
    private Bike bike;
    private LocalDateTime startTime;
    private LocalDateTime returnTime;
    
    //constructeur
    public Rental(User user, Bike bike, LocalDateTime startTime) {
        this.user = user;
        this.bike = bike;
        this.startTime = startTime;
        this.returnTime = null;
    }

    public User getUser() {
        return user;
    }
    public Bike getBike() {
        return bike;
    }
    public LocalDateTime getStartTime() {
        return startTime;
    }
    public LocalDateTime getreturnTime() {
        return returnTime;
    }    
    public boolean isActive(){
        return returnTime == null;
    }
    public void finish(LocalDateTime returnTime){
        if (returnTime.isBefore(this.getStartTime())){
            throw new IllegalStateException("l'heure de retour ne peut etre avant celle de depart");
        }
        this.returnTime= returnTime;
    }
    public Duration getDuration(){
        if (this.returnTime == null){
            throw new IllegalStateException("la location n'est pas encore terminee");
        }
        return Duration.between(this.startTime, this.returnTime);
    }
}

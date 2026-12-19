package Mobility.domain;

public class Bike {
    private final String id;
    private boolean available;

    // constructeur 
    public Bike(String id) {
        this.id = id;
        this.available = true;
    }

    public String getId() {
        return id;
    }

    public boolean isAvailable() {
        return available;
    }
    public void setAvailable(boolean available) {
        this.available = available;
    }
    protected boolean SpecificConditions(){return true;}
    
    public final boolean canBeRented(){
       return isAvailable() && SpecificConditions();
    }
}

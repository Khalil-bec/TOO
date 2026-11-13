package Mobility;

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
    public boolean canBeRented(){
        if (this.isAvailable()){return true;}
        else {return false;}
    }
}

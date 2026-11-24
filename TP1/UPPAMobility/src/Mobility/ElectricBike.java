package Mobility;

public class ElectricBike extends Bike {
    private int batteryLevel;

    public ElectricBike(String id , int batteryLevel){
        super(id);
        if (batteryLevel<0 || batteryLevel>100){ throw new IllegalArgumentException("Invalid batter level");}
        else {this.batteryLevel=batteryLevel;}
    }
    public int getBatteryLevel (){
        return this.batteryLevel;
    }
    @Override 
    public boolean canBeRented(){
        if (super.canBeRented() && this.batteryLevel>=10){return true;}
        else {return false;}
    }
}

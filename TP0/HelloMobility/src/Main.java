import mobility . HelloMobility ;

public class Main {
    public static void main ( String [] args ) {
        HelloMobility . info () ;
        HelloMobility service =
        new HelloMobility ( " UPPA Mobility " , " Pau " ) ;
        service . greetUser ( " Alice " ) ;
    }
}
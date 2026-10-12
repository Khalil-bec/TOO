import mobility . HelloMobility ;

public class Main {
    public static void main ( String [] args ) {
        HelloMobility . info () ;
        HelloMobility service =
        new HelloMobility ( " UPPA Mobility " , " Pau ",2020 ) ;
        service . greetUser ( " Alice " ) ;
        HelloMobility secondService =
        new HelloMobility ( " Campus Mobility " , " Bayonne " , 2026) ;
    }
}
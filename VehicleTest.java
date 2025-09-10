public class VehicleTest {
    public static void main(String[] args) {
        Vehicle car = new Vehicle();

        Vehicle bus = new Vehicle("Toyota" ,100);
                   bus.display();

        Vehicle Truck = new Vehicle();
                Truck.setMake("hino");
                Truck.setMilesPerGallon(90);
                Truck.display();

        Vehicle sepeda = new Vehicle("beat" , 2);
                      sepeda.display();

        Vehicle kereta = new Vehicle("ijenexpress" , 560);
                      kereta.display();
        
        
       
    }
}

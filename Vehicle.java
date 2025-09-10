public class Vehicle {
    //property/atribut/variable
    private String make;
    private int milesPerGallon; 

     // Default Constructor
     public Vehicle() {
        make = "BMW";
        milesPerGallon = 50;
     }
     //Construktor Paramenter
     public Vehicle(String m, int mpg){
     }
     //Geterr
     public String getMake(){
            return make;
     }

     public int getMilesPerGallon(){
            return milesPerGallon;
     }

     //seter
     public void setMake(String m){
               make= m;
     }

     public void setMilesPerGallon(int mpg){
                   milesPerGallon = mpg;
     }
       public void display() {
         System.out.println("Make: " + make);
         System.out.println("Miles per Gallon: + milesPerGallon");
       }
}

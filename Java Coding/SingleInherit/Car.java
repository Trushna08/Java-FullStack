package SingleInherit;

 class Vehicle {
     void Electrical() {
         System.out.println("Electrical Vehicle");
     }
 }
     class Ride extends Vehicle {
         void Petrol() {
             System.out.println("Petrol/Diesel Vehicle");
         }
     }

     public class Car{
        static void main(String[] args) {
             Ride r= new Ride();
             r.Electrical();
             r.Petrol();
         }
     }



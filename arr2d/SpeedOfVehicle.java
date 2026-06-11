/*An interface class contains behaviors that a concrete class implements. Write Java code to do the following with respect to interface and concrete classes:
a. Create an interface class called Vehicle with the following method:
•	speed() which returns the speed of the vehicle.
b. Create a concrete class called Car which is a type of Vehicle with the following properties:
•	An attribute horsepower.
•	A constructor that takes parameters to set the horsepower attribute.
•	A speed() method that returns the speed of the car using the formula horsepower * 2.
c. Create a main method to create a Car object and call its speed() method. State what would be the speed for your object. */
 

interface Vehicle{
 double speed();
}

class Car implements Vehicle{
   private double hp;

   Car(double hp){
    this.hp = hp;
  }

 public double speed() {
    return hp * 2;
 }
}

public class SpeedOfVehicle{

  public static void main(String[] args){
     Car car = new Car(45);
     double speedOfCar = car.speed();
     System.out.println("The speed of car is " + speedOfCar + "hp.");
  }
}





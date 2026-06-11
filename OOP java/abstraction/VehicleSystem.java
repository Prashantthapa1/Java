// Vehicle System

abstract class Vehicle{
  public abstract void start();
  public abstract void stop();
  public abstract void fuel();
}

 class Car extends Vehicle{
  private String startmsg, stopmsg; 
  private float litre;

  Car(String startmsg, String stopmsg, float litre){
    this.startmsg = startmsg;
    this.stopmsg = stopmsg;
    this.litre = litre;
  }

 float getLitre(){
  return litre;
  }

  @Override
   public void start() {
     System.out.println(startmsg);
   }

  @Override
  public void stop() {
      System.out.println(stopmsg);
   }

  @Override
   public void fuel() {
      System.out.println(litre);
   }	
 }

public class VehicleSystem{
 public static void main(String[] args) {

  Car car = new Car("car started", "car stopped" , 2.4f);
  car.start();
  car.stop();
  System.out.println("car fuel in litre : " + car.getLitre());

 }
}






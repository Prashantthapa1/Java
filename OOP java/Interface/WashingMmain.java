
//create an interface named appliance that contains: 
// A method powerConsumption() which returns the power consumption of the appliance.

interface Appliance{
 public double powerConsumption();
}

class WashingMachine implements Appliance{
  double wattage;

  WashingMachine(double wattage){
    this.wattage = wattage;
  }

  @Override
  public double powerConsumption(){
	double power;
	return power = wattage * 2;
  }
}

 public class WashingMmain{

  public static void main(String[] args) {
    WashingMachine wm = new WashingMachine(40);

    double powerCons = wm.powerConsumption();
    System.out.println("Power consumed by washing machine is : " + powerCons + " wattage."); 	

  }
 }


//Smart Home Appliance Control System

import java.util.Scanner;

interface SmartDevices{
    boolean turnOn();
    boolean turnOff();
}

class Fan implements SmartDevices{
    private String onOrOff = "off";

    void setOnOrOff(String onOrOff) {
        this.onOrOff = onOrOff;
    }

    String getOnOrOff() {
        return onOrOff;
    }

    public boolean turnOn() {
        if ("on".equals(onOrOff)) {
            System.out.println("Fan is already on.");
            return false;
        }
	setOnOrOff("on");
        return true;
    }

    public boolean turnOff() {
        if ("off".equals(onOrOff)) {
            System.out.println("Fan is already off.");
            return false;
        }
	setOnOrOff("off");
        return true;
    }
}

public class HomeAppliance {
    public static void main(String[] args) {
        String onOrOff;
        Scanner sc = new Scanner(System.in);
        Fan fan = new Fan();

        while (true) {
            System.out.println("write on or off to turn appliances.");
            System.out.println("Write break to end the process. ");
            System.out.print("Do you want to turn on or off fan? ");

            onOrOff = sc.nextLine().trim().toLowerCase();

	    if(onOrOff.equals("break")){
		System.out.println("exiting the system...");
		break;
	    }

            if(onOrOff.equals("on")){
                if(fan.turnOn()) {
                    System.out.println("Fan is turned on.");
                }
	     }else if(onOrOff.equals("off")){
                    if(fan.turnOff()){
                        System.out.println("Fan is turned off.");
                    }
                }else {
		   System.out.println("Invalid input.");
		} 
        }
	sc.close();
    }
}







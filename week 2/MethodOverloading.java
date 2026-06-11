
public class MethodOverloading{

 final float PI = 3.14f;

   public static void main(String [] args) {
	MethodOverloading obj = new MethodOverloading();
	double radius = 4.5;
	double length = 5;
	double breadth = 7;
	int a = 4;
	int b = 5;
	int h = 6;

	double areaOfCircle = obj.area(radius);
	System.out.println("area of circle is " + areaOfCircle );

	double areaOfRect = obj.area(length, breadth);
	System.out.println("area of rectangle is " + areaOfRect );

	double areaOfTrapezium = obj.area(a, b, h);
	System.out.println("area of trapezium is " + areaOfTrapezium );

    }

	public double area(double radius) {
	   return PI * radius * radius;
	}

	public double area(double length, double breadth){
	   return length * breadth;
	}

	public double area(int a, int b, int h) {
	   return (a + b) * h;
	}

}
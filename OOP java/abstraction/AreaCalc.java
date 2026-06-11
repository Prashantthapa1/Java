// Shape Area Calculation: 

 abstract class Shape{
  public abstract double calculateArea();
}

class Circle extends Shape{
  private float radius;
  private static final float PI = 3.14f;

  Circle(float radius) {
   this.radius = radius;
  }

 float getRadius(){
  return radius;
 }

   @Override
   public double calculateArea(){
     return PI * radius * radius;
   }
}

class Rectangle extends Shape{
  private float length, breadth;

  Rectangle (float length, float breadth){
	this.length = length;
	this.breadth = breadth;
  }

  float getLength(){
   return length;
  }

 float getBreadth() {
  return breadth;
 } 

 @Override
 public double calculateArea(){
   return length * breadth;
  }

}

 public class AreaCalc{

 public static void main(String[] args) {
   Circle circle = new Circle(5f);
   Rectangle rect = new Rectangle(2f, 4.5f);

   double areaOfCircle = circle.calculateArea();
   System.out.println("Area of circle with radius " + circle.getRadius() + "cm is "+ areaOfCircle + " sq.cm ");

   double areaOfRect = rect.calculateArea();
   System.out.println("Area of Rectangle with " + rect.getLength() + "cm " +" and " + rect.getBreadth() + "cm is " + areaOfRect + " sq.cm");
 }
}








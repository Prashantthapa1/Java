
class Animal{
  public String makeSound(){
	return "Animals make sound. ";
  }
}

class Dog extends Animal{
  @Override
  public String makeSound(){
	return "Dog sound: Vowww vowww!!";
  }
}

class Cat extends Animal{
  @Override
  public String makeSound(){
	return "Cat sound: meowwwww!!!!";
  }
}

class Human extends Animal{
  @Override
  public String makeSound(){
	return "Human sound: Bolneeee lagiiiii........";
  }
}

public class AnimalSound{
  public static void main(String [] args) {

	Animal dog = new Dog();
	Animal cat = new Cat();
	Animal human = new Human();

	Animal[] animals = new Animal[3];

	animals[0] = dog;
	animals[1] = cat;
	animals[2] = human;
	
	for (Animal a: animals) {
	   System.out.println(a.makeSound());
	}
  }
}

















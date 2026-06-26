package LiskovSubstitutionPrinciple;


interface Bird{
	void fly();
}

interface Animal{
	void eat();
}

class Parrot implements Bird{

	@Override
	public void fly() {
		System.out.println("Parrot can flying....");
	}
	
}

class Dog implements Animal{

	@Override
	public void eat() {
		System.out.println("Dog is eating...");		
	}
	
}
public class LiskovSubstitutionPrinciple {
	public static void main(String[] args) {
		Bird bird = new Parrot();
		bird.fly();
		Dog dog = new Dog();
		dog.eat();
		
	}
}

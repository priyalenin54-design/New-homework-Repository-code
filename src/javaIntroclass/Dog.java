package javaIntroclass;

public class Dog extends Animal {

	
	String food;

	public void bark() {
		
	System.out.println("Dog is barking");
	}

	public static void main(String[] args) {
		Dog d = new Dog();
		d.eat();
		d.bark();
		
	}
	
	
}

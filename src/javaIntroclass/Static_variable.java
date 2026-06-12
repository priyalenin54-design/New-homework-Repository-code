package javaIntroclass;

public class Static_variable {

	int age = 35;
	int salary =35000;
	int price = 440;
	
	
	public int age() {
	return age;
	}
	public void studentsalary() {
		System.out.println(salary);
	
	}
	
	
	public static void main(String[] args) {
		
		Static_variable student = new Static_variable();
		System.out.println(student.age());
		student.studentsalary();	
		System.out.println("price is  " + student.price);
		student.price = 500;
		System.out.println("Updated price is now  " + student.price);
	}
	
	
	
	
	
	
	
}

package javaIntroclass;

public class NonStatic {

	
	static String CompanyName = "Comcast";
	int count = 10000;

public String PrintcompanyName() {
	return CompanyName;
}

public int PrintCount() {
	return count++;
}
	
public static void main(String[] args) {
	NonStatic c = new NonStatic();
	System.out.println(c.PrintcompanyName());
	System.out.println(c.PrintCount());
}


	
}
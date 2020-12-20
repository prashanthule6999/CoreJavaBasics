package AllConcepts;

public class Constructor_Concept {

	String name;
	String type;

	public void m1(String name) {
		this.name = name;
		System.out.println(name + " m1");
	}

	public void m2(String name, String type) {
		this.name = name;
		this.type = type;
		System.out.println(name + " m2" + type);
	}

	public static void main(String[] args) {
		Constructor_Concept obj = new Constructor_Concept();
		obj.m1("Parameterized");

		Constructor_Concept obj1 = new Constructor_Concept();
		obj1.m2("Parameterized", "P");
	}
}

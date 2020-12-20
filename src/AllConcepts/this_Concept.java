package AllConcepts;

public class this_Concept {

	public this_Concept() {
		System.out.println("Prashant");
	}

	public this_Concept(String name) {
		this();
		System.out.println(name);
	}

	public static void main(String args[]) {
		this_Concept obj = new this_Concept("Hule");
	}
}

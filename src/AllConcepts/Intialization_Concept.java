package AllConcepts;

public class Intialization_Concept {

	String name;
	String comp;

	public Intialization_Concept(String name, String comp) {
		this.name = name;
		this.comp = comp;
		System.out.println(name + "  " + comp);
	}

	public static void main(String[] args) {
		new Intialization_Concept("Prashant", "Capgemini & MASTEK");
	}

}

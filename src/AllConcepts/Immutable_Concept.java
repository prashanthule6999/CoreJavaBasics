package AllConcepts;

public final class Immutable_Concept {

	final String name;

	Immutable_Concept(String name) {
		this.name = name;
	}

	public String getfname() {
		return name;
	}

	public static void main(String[] args) {

		Immutable_Concept obj = new Immutable_Concept("Prashant");
		System.out.println(obj.getfname());

	}

}

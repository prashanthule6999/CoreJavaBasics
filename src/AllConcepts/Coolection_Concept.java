package AllConcepts;

import java.util.LinkedList;
import java.util.List;

public class Coolection_Concept {

	String name;
	int age;
	String degree;

	Coolection_Concept(String name, int age, String degree) {
		this.name = name;
		this.age = age;
		this.degree = degree;
	}

	public static void main(String[] args) {
		Coolection_Concept d1 = new Coolection_Concept("Prashant", 26, "MSc");
		Coolection_Concept d2 = new Coolection_Concept("Raju", 52, "SSC");
		Coolection_Concept d3 = new Coolection_Concept("Roshan", 24, "BSC");
		Coolection_Concept d4 = new Coolection_Concept("Sunita", 47, "7th");
		Coolection_Concept d5 = new Coolection_Concept("Rohan", 22, "HSC");

		List<Coolection_Concept> list = new LinkedList<Coolection_Concept>();
		list.add(d1);
		list.add(d2);
		list.add(d3);
		list.add(d4);
		list.add(d5);

		list.forEach(l -> System.out.println(l));

	}

	@Override
	public String toString() {
		return "Coolection_Concept [name=" + name + ", age=" + age + ", degree=" + degree + "]";
	}
}

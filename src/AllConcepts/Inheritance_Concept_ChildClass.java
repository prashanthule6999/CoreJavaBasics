package AllConcepts;

public class Inheritance_Concept_ChildClass extends Inheritance_Concept_ParentClass {

	public void addition() {
		int a = 20, b = 20;
		int c = a + b;
		System.out.println(c);
	}

	public static void main(String args[]) {
		Inheritance_Concept_ParentClass obj = new Inheritance_Concept_ChildClass();
		obj.addition();

		System.out.println(obj instanceof Inheritance_Concept_ParentClass);
	}
}

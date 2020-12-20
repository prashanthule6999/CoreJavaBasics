package AllConcepts;

public class String_Concepts {

	public static void main(String[] args) {
		String a = "Prashant";
		String b = "Prashant";
		System.out.println(a.equals(b));
		System.out.println(a == b);

		String c = new String("Prashant");
		String d = new String("Prashant");
		System.out.println(a.equals(c));
		System.out.println(a == c);

		System.out.println(c.equals(d));
		System.out.println(c == d );

	}

}

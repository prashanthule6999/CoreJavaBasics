package AllConcepts;

public class Anonymous_Concept {

	public void factorial(int n) {
		int fact = 1;
		for (int i = 1; i <= n; i++) {
			fact = fact * i;
		}
		System.out.println(fact);
	}

	public static void main(String[] args) {
		new Anonymous_Concept().factorial(5);
	}
}

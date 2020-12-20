package Practice;

import java.util.ArrayList;

public class Unique_Number {

	public static void main(String args[]) {
		int num[] = { 1, 1, 1, 2, 2, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 6, 9, 9, 9, 7, 3 };

		ArrayList<Integer> al = new ArrayList<Integer>();

		for (int i = 0; i < num.length; i++) {
			int k = 0;
			if (!al.contains(num[i])) {
				al.add(num[i]);
				k++;
				for (int j = i + 1; j < num.length; j++) {
					if (num[i] == num[j]) {
						k++;
					}
				}
				// System.out.println(num[i] + " repeats " + k + " times");
			}
			if (k == 1) {
				System.out.println(num[i] + " is unique number");
			}

		}

	}

}

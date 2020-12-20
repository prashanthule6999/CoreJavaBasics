package AllConcepts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class Collections {

	public static void main(String[] args) {

		int num[] = { 1, 2, 3, 4, 1, 1, 2, 3, 3, 3, 4, 4, 4, 5 };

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

				System.out.println(num[i] + " repeats " + k + " times");
			}
		}
	}
}

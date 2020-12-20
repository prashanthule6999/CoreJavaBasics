package Practice;

import java.util.ArrayList;

public class Unique_String {

	public static void main(String[] args) {
		String cities[] = { "Goa", "Sikkim", "Manipur", "Pune", "Mumbai", "Pune" };

		ArrayList<String> al = new ArrayList<String>();

		for (int i = 0; i < cities.length; i++) {

			int k = 0;
			if (!al.contains(cities[i])) {
				al.add(cities[i]);
				k++;

				for (int j = i + 1; j < cities.length; j++) {
					if (cities[i].equals(cities[j])) {
						k++;
					}
				}
				System.out.println(cities[i] + " repeats " + k + " times");
			}
		}
	}

}

 package Practice;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Unique_String_Using_Map {

	public static void main(String[] args) {

		String cities[] = { "Goa", "Sikkim", "Manipur", "Pune", "Mumbai", "Pune", "Goa" };

		Map<String, Integer> map = new HashMap<String, Integer>();

		for (String city : cities) {
			if (map.get(city) == null) {
				map.put(city, 1);
			} else {
				map.put(city, map.get(city) + 1);
			}
		}

		for (Entry<String, Integer> mp : map.entrySet()) {
			System.out.println(mp.getKey() + " repeats " + mp.getValue() + " times");
		}

	}
}

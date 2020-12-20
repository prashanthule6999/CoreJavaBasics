package AllConcepts;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Collection_Map_Concept {

	public static void main(String[] args) {

		HashMap<Integer, String> map = new HashMap<Integer, String>();
		map.put(14632, "Prashant");
		map.put(14633, "Roshan");
		map.put(14634, "Varun");
		map.put(14635, "Mannan");
		map.put(14636, "Laksh");
		map.put(14637, "Harsh");

		Set set = map.entrySet();
		Iterator it = set.iterator();
		while (it.hasNext()) {
			Map.Entry mp = (Map.Entry) it.next();
			System.out.println(mp.getKey() + " " + mp.getValue());
		}

	}

}

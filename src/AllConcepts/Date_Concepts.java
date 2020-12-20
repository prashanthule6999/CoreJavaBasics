package AllConcepts;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

public class Date_Concepts {

	public static void main(String[] args) {
		SimpleDateFormat obj = new SimpleDateFormat("hh:mm aa");
		obj.setTimeZone(TimeZone.getTimeZone("IST"));
		String time = obj.format(new Date());
		int tim = Integer.parseInt(time);
		System.out.println(tim);

	}

}

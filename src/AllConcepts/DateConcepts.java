package AllConcepts;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateConcepts {

	public static void main(String args[]) {

		Date date = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");

		System.out.println(sdf.format(date));

		SimpleDateFormat sdf1 = new SimpleDateFormat("MM/dd/yyyy  hh:mm:ss");

		System.out.println(sdf1.format(date));
		System.out.println(date.toString());
	}
}

package dateFormat;

import java.text.DateFormat;
import java.util.Date;
import java.util.Locale;

public class Test1 {

	public static void main(String[] args) {

		// public static DateFormat getDateInstance(int dateStyle,Locale l)
		// Where the dateStyle may be 0,1,2 and 3.

		Locale l = new Locale("en", "US");
		DateFormat df = DateFormat.getDateInstance(0, l);
		System.out.println("en   US  :" + df.format(new Date()));

		Locale l1 = new Locale("te", "IN");
		DateFormat df1 = DateFormat.getDateInstance(0, l1);
		System.out.println("te   IN  :" + df1.format(new Date()));

		Locale l2 = new Locale("it", "IT");
		DateFormat df2 = DateFormat.getDateInstance(0, l2);
		System.out.println("it  IT  :" + df2.format(new Date()));

		Locale l3 = new Locale("fr", "FR");
		DateFormat df3 = DateFormat.getDateInstance(0, l3);
		System.out.println("fr  FR  :" + df3.format(new Date()));

		System.out.println();

		Locale l11 = new Locale("en", "US");
		DateFormat df11 = DateFormat.getDateInstance(1, l11);
		System.out.println("en   US  :" + df11.format(new Date()));

		Locale l12 = new Locale("te", "IN");
		DateFormat df12 = DateFormat.getDateInstance(1, l12);
		System.out.println("te   IN  :" + df12.format(new Date()));

	}

}

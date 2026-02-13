package numberFormat;

import java.text.NumberFormat;
import java.util.Locale;

public class Test1 {

	public static void main(String[] args) {

		Locale l = new Locale("en", "US");
		NumberFormat nf = NumberFormat.getInstance(l);
		System.out.println("en  US   :" + nf.format(987654321.1234));

		Locale l1 = new Locale("hi", "IN");
		NumberFormat nf1 = NumberFormat.getInstance(l1);
		System.out.println("hi  IN  :" + nf1.format(987654321.1234));

		Locale l2 = new Locale("en", "CA");
		NumberFormat nf2 = NumberFormat.getInstance(l2);
		System.out.println("en  CA  :" + nf2.format(987654321.1234));

		Locale l3 = new Locale("it", "IT");
		NumberFormat nf3 = NumberFormat.getInstance(l3);
		System.out.println("it  IT  :" + nf3.format(987654321.1234));

		Locale l4 = new Locale("sp", "SP");
		NumberFormat nf4 = NumberFormat.getInstance(l4);
		System.out.println("sp   SP  :" + nf4.format(987654321.1234));

		Locale l5 = new Locale("fr", "FR");
		NumberFormat nf5 = NumberFormat.getInstance(l5);
		System.out.println("fr   FR  :" + nf5.format(987654321.1234));

		Locale l6 = new Locale("ar", "EG");
		NumberFormat nf6 = NumberFormat.getInstance(l6);
		System.out.println("ar   EG  :" + nf6.format(987654321.1234));
	}

}

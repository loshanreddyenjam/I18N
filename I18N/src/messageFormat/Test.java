package messageFormat;

import java.util.Locale;
import java.util.ResourceBundle;

public class Test {

	public static void main(String[] args) {

		Locale l = new Locale("hi", "IN");
		ResourceBundle rb = ResourceBundle.getBundle("messageFormat.abc", l);
		System.out.println("hi  IN  :" + rb.getString("welcome"));

		Locale l1 = new Locale("en", "US");
		ResourceBundle rb1 = ResourceBundle.getBundle("messageFormat.abc", l1);
		System.out.println("en US  :" + rb1.getString("welcome"));

		Locale l2 = new Locale("it", "IT");
		ResourceBundle rb2 = ResourceBundle.getBundle("messageFormat.abc", l2);
		System.out.println("it  IT  :" + rb2.getString("welcome"));

	}

}

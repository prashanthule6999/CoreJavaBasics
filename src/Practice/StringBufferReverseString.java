package Practice;

import java.util.Scanner;

public class StringBufferReverseString {

	public static void main(String[] args) {

		Scanner scr = new Scanner(System.in);
		System.out.println("Enter string to reverse :-");
		String s = scr.nextLine();
		StringBuffer sb = new StringBuffer(s);
		System.out.println("Reversed string is " + sb.reverse());

	}

}

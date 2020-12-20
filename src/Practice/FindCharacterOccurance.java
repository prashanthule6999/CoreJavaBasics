package Practice;

import java.util.Scanner;

public class FindCharacterOccurance {

	public static void main(String[] args) {

		Scanner scr = new Scanner(System.in);
		System.out.println("Enter the number to counter occurance of i :-");
		String c = scr.nextLine();

		int len = c.length();

		String a[] = c.split("");
		int count = 0;

		for (int i = 0; i < len; i++) {
			if (a[i].equalsIgnoreCase("i")) {
				count++;
			}
		}
		System.out.println("Number of a is :-" + count);
	}

}


package Practice;

import java.util.Scanner;

/* 0 1 2 3 4 5 6 7 
   p r a s h a n t
   1 2 3 4 5 6 7 8
*/

public class ReverseString {

	public static void main(String[] args) {

		Scanner scr = new Scanner(System.in);
		System.out.println("Enter string to reverse :-");

		String name = scr.nextLine();
		String revString = "";

		int len = name.length();

		for (int i = len - 1; i >= 0; i--) {
			revString = revString + name.charAt(i);

		}

		System.out.println("Reverse String is :-"+revString);
	}

}


//Even or Odd

package Assignment;

import java.util.Scanner;

public class Ass2 {

	public static void main(String[] args) {

		Scanner scr = new Scanner(System.in);
		System.out.println("Enter number to check even or odd ?");
		int num = scr.nextInt();

		if (num % 2 == 0) {
			System.out.println("Entered number is even");
		} else {
			System.out.println("Entered number is odd");
		}
		scr.close();
	}
}

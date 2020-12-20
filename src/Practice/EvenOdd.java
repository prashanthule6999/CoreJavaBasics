package Practice;

import java.util.Scanner;

public class EvenOdd {

	public static void main(String[] args) {

		Scanner scr = new Scanner(System.in);
		System.out.println("Enter number to check EVEN or ODD :-");
		int num = scr.nextInt();
		if (num % 2 == 0)

			System.out.println("It is EVEN");
		else
			System.out.println("It is ODD");

	}

}

package Practice;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {

		Scanner scr = new Scanner(System.in);
		System.out.println("Enter number to check PALINDROME :-");
		int num = scr.nextInt();
		int revNum = 0, remainder;
		int ogNum = num;

		while (num != 0)

		{
			remainder = num % 10;
			revNum = revNum * 10 + remainder;
			num = num / 10;

		}

		System.out.println("Entered number is :-" + revNum);

		if (revNum == ogNum) {
			System.out.println("It is PALINDROME");
		} else {
			System.out.println("It is NOT PALINDROME");
		}
	}

}

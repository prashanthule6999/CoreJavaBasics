package Practice;

import java.util.Scanner;

public class Amstrong {

	public static void main(String[] args) {
		Scanner scr = new Scanner(System.in);
		System.out.println("Enter number to check AMSTRONG :-");
		int num = scr.nextInt();
		int remainder, result = 0;
		int ogNum = num;

		while (num != 0) {
			remainder = num % 10;
			result = result + (remainder * remainder * remainder);
			num = num / 10;

		}
		System.out.println("Entered number is :-"+result);
		if (ogNum == result) {
			System.out.println("It is AMSTRONG");
		} else {
			System.out.println("It is NOT AMSTRONG");
		}
	}

}

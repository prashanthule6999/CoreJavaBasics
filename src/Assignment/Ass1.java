// Addition of two numbers

package Assignment;

import java.util.Scanner;

public class Ass1 {

	public static void main(String[] args) {

		Scanner scr = new Scanner(System.in);
		System.out.println("Enter 1st number");
		int num1 = scr.nextInt();

		System.out.println("Enter 2nd number");
		int num2 = scr.nextInt();

		int result = num1 + num2;
		System.out.println("Addition of number is : " + result);

		scr.close();
	}

}

//Addition of binary number

package Assignment;

import java.util.Scanner;

public class Ass3 {

	public static void main(String[] args) {

		int i = 0, carry = 0;
		long b1, b2;

		long[] sum = new long[3];

		Scanner scr = new Scanner(System.in);

		System.out.println("Enter 1st binary number");
		b1 = scr.nextLong();

		System.out.println("Enter 2nd binary number");
		b2 = scr.nextLong();

		scr.close();

		while (b1 != 0 || b2 != 0) {
			sum[i++] = (int) ((b1 % 10 + b2 % 10 + carry) % 2);
			carry = (int) ((b1 % 10 + b2 % 10 + carry) / 2);
			b1 = b1 / 10;
			b2 = b2 / 10; 
		}
 		if (carry != 0) {
			sum[i++] = carry;
		}

		--i;

		System.out.println("Output: ");
		while (i >= 0) {
			System.out.println(sum[i--]);
		}
		System.out.println("\n");
	}
}

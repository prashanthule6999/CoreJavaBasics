package Practice;

import java.util.Scanner;

public class PrimeNumber {

	public static void main(String[] args) {

		int num = 2;
		boolean flag = false;

		for (int i = 2; i <= num / 2; ++i) {
			if (num % i == 0) {
				flag = true;
				break;
			}

		}
		if (!flag)

			System.out.println("It is Prime");
		else
			System.out.println("It is NOT Prime");

	}

}

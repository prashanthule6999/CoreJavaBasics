package Assignment;

public class FirstExectuableProgram {

	public static void min(int a[][]) {
		int min = a[0][0];
		int minCol = 0;

		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a.length; j++) {

				if (a[i][j] < min) {
					min = a[i][j];
					minCol = j;
				}
			}
		}
		System.out.println("Minimum " + min);

		int k = 0;
		int max = a[0][minCol];

		while (k < a.length) {
			if (a[k][minCol] > max) {
				max = a[k][minCol];

			}
			k++;
		}

		System.out.println("Maximum " + max);

	}

	public static void main(String[] args) {

		int a[][] = { { 2, 4, 5 }, { 3, 2, 10 }, { 1, 2, 0 } };
		// int a[] = { 9, 77, 33, 66, 4, 100, 8, 1, 2, 3, 4, 5 };
		min(a);

	}
}
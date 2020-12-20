package Practice;

public class Min_Max_in_Array {

	public static void main(String args[]) {

		int a[][] = { { 2, 4, 5 }, { 3, 0, 7 }, { 1, 12, 9 } };

		int min = a[0][0];
		int minCol = 0;

		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if (min > a[i][j]) {
					min = a[i][j];
					minCol = j;
				}
			}
		}
		System.out.println("Minimum " + min);

		int max = a[0][minCol];
		int k = 0;

		while (k < 3) {
			if (max < a[k][minCol]) {
				max = a[k][minCol];
			}
			k++;   
		}

		System.out.println("Maximum " + max);
	}
}
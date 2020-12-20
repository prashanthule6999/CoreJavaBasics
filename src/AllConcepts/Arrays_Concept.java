package AllConcepts;

public class Arrays_Concept {

	public static void main(String args[]) {

		int a[][] = { { 2, 4, 5 }, { 3, 0, 7 }, { 1, 12, 9 } };

		int min = a[0][0];
		int minCol = 0, i, j = 0;

		for (i = 0; i < 3; i++) {
			for (j = 0; j < 3; j++) {

				if (min > a[i][j]) {
					min = a[i][j];
					minCol = j;
				}

			}

		}
		System.out.println("Minimun " + min);

		int max = a[0][minCol];
		int k = 0;
		while (k < 3)

		{
			if (max < a[k][minCol]) {
				max = a[k][minCol];
			}
			k++;
		}

		System.out.println("Maximun " + max);
	}

}

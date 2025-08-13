import java.util.Scanner;

public class Problem3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

		int t;
		if (a%2==0) {
			t = a-1;
		} else {
			t = a;
		}
        for (int i = 0; i < t; i++) {
            int oddNum = 2 * i + 1;
            System.out.print(oddNum);
            if (i < t - 1) {
                System.out.print(", ");
            }
        }
        sc.close();
    }
}

import java.util.Scanner;

public class Problem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // input
        System.out.print("Enter a number (x): ");
        int x = sc.nextInt();

        // generate series
        for (int i = 1; i <= x; i++) {
            System.out.print((2 * i - 1));
            if (i < x) {
                System.out.print(", ");
            }
        }

        sc.close();
    }
}

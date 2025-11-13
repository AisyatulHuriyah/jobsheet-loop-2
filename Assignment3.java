import java.util.Scanner;

public class Assignment3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of N (Min N value is 3): ");
        int N = sc.nextInt();

        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= N; j++) {
                if (i == 1 || i == N || j == 1 || j == N) {
                    // %-3d memberi lebar kolom 3 karakter agar rapi
                    System.out.printf("%-3d", N);
                } else {
                    System.out.printf("%-3s", " ");
                }
            }
            System.out.println();
        }
    }
}

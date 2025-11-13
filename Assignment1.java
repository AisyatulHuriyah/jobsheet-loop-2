import java.util.Scanner;

public class Assignment1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of N (Min N value is 3): ");
        int N = sc.nextInt();
        
        for (int i = 1; i<= N; i++) {
            for (int s = N; s>i; s--) {
                System.out.print(" ");
            }
            for (int j = 1; j<= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
        sc.close();
    }
}
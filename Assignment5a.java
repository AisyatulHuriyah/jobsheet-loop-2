public class Assignment5a {
    public static void main(String[] args) {
        for (int i = 10; i > 0; i--) {  // i menurun dari 10 ke 1
            for (int j = 0; j < i; j++) { // j mulai dari 0 naik sampai j < i
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

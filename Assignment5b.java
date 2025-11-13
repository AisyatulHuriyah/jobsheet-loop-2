public class Assignment5b {
    public static void main(String[] args) {
        char alpha = 'a';
        int i = 1;

        while (i <= 5) {
            int j = 1;
            while (j <= 2 * i - 1) {
                System.out.print(alpha);
                alpha++;
                j++;
            }
            System.out.println();
            i++;
        }
    }
}

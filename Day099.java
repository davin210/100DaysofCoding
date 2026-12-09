import java.util.Scanner;

public class day99 {
    public static void main(String[] args) {
        Scanner q = new Scanner(System.in);
        int batas = q.nextInt();

        for (int i = 2; i <= batas; i++) {
            boolean isPrima = true;

            for (int j = 2; j * j <= i; j++) {
                if (i % j == 0) {
                    isPrima = false;
                    break;
                }
            }

            if (isPrima) {
                System.out.print(i + " ");
            }
        }

        q.close();
    }
}

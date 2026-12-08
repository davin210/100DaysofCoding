import java.util.Scanner;

public class day98 {
    public static int fibonacci(int a){
        if (a==0) {
            return 0;
        }
        if (a==1) {
            return 1;
        }
        return fibonacci(a-1)+fibonacci(a-2);
    }
    public static void main(String[] args) {
        Scanner q= new Scanner (System.in);
        System.out.print("Masukkan jumlah deret angka:");
        int a= q.nextInt();
        System.out.printf("Jumlah deret fibonacci sebanyak %d angka:",a);
        for (int i = 0; i < a; i++) {
            System.out.printf("%-3d,",fibonacci(i));
        q.close();
        }
    }
}

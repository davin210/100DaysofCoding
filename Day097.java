import java.util.Scanner;

public class day97 {
    public static long rekursi(long a){
        if (a <=1) {
            return 1;
        }else{
            return a*rekursi(a-1);
        }
    }
    public static void main(String[] args) {
        Scanner q= new Scanner(System.in);
        System.out.println("=== PROGRAM FAKTORIAL ===");
        System.out.print("Masukkan nilai:");
        long a= q.nextInt();
        System.out.printf("Faktorial dari %d adalah %d",a,rekursi(a));
        q.close();
    }
}

import java.util.Scanner;

public class day92 {
    public static void main(String[] args) {
        Scanner q= new Scanner (System.in);
        System.out.println("Masukkan nilai yang ingin dibulatkan :");
        double a= q.nextDouble();
        System.out.println("hasil pembulatan ke atas :"+Math.ceil(a));
        System.out.println("hasil pembulatan ke bawah :"+Math.floor(a));
        System.out.println("hasil pembulatan ke angka desimal terdekat:"+Math.round(a));
        q.close();
    }
}

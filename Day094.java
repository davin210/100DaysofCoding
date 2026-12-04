import java.util.Scanner;

public class day94 {
    public static void totalbelajnaan(float harga,int jumlah) {
        System.out.println("Total harga adalah "+harga*jumlah);
    }
    public static void main(String[] args) {
        Scanner q= new Scanner(System.in);
        System.out.println("=== MENGHITUNG HARGA DAGING SAPI ===");
        System.out.println("Harga :");
        float harga=q.nextFloat();
        System.out.println("berat per-KG :");
        int jumlah =q.nextInt();
        totalbelajnaan(harga, jumlah);
        q.close();
    }
}

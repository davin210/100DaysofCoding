import java.util.Scanner;

public class day90 {
    public static int luaspesegi(int sisi) {
        return sisi*sisi;
    }
    public static void main(String[] args) {
        Scanner q= new Scanner(System.in);
        System.out.print("Masukkan panjang sisi:");
        int luas =q.nextInt();
        System.out.printf("Luas persegi dari %d : %d",luas,luaspesegi(luas));
        q.close();
    }
    
}

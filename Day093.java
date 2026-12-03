import java.util.Scanner;

public class day93 {
    public static void nama() {
        System.out.println("+++SELAMAT DATANG DI RUMAH MAS AMBA+++");
    }
    public static void BIODATA(String nama,int umur) {
        System.out.println("Nama :"+nama);
        System.out.println("Umur :"+umur);
        
    }
    public static String ijin(int umur) {
        if (umur>=18) {
            return "Silahkan masuk";
        }else{
            return "Gak boleh masuk";
        }
        
    }
    public static void main(String[] args) {
        Scanner q= new Scanner(System.in);
        nama();
        System.out.print("Nama:");
        String nama = q.nextLine();
        System.out.print("Umur:");
        int umur = q.nextInt();
        System.out.println();
        BIODATA(nama, umur);
        System.out.println(ijin(umur));
        q.close();
    }
}

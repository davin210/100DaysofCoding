import java.util.Scanner;

public class day91 {
    public static int mencarinilairatrata(int a, int b,int c,int d) {
        int hasil=(a+b+c+d)/4;
        return hasil;
    }
    public static void main(String[] args) {
        Scanner q= new Scanner(System.in);
        System.out.print("Masukkan nilai a:");
        int a=q.nextInt();
        System.out.print("Masukkan nilai b:");
        int b=q.nextInt();
        System.out.print("Masukkan nilai c;");
        int c=q.nextInt();
        System.out.print("Masukkan nilai d:");
        int d=q.nextInt();
        int hasil=mencarinilairatrata(a, b, c, d);
        System.out.print("Nilai rata ratanya adalah "+hasil);
        q.close();
    }
}

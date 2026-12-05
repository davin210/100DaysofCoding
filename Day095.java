import java.util.Scanner;

public class day95 {
   public static int tambah(int a, int b) {
    return a+b;
   } 
   public static int kurang(int a,int b) {
    return a-b;
   }
   public static int kali(int a,int b) {
    return a*b;
   }
   public static int bagi(int a,int b) {
    return a/b;
   }
   public static int modulos(int a,int b) {
    return a%b;
   }
   public static void main(String[]arg) {
    Scanner q=new Scanner(System.in);
    int s=q.nextInt();
    int e=q.nextInt();
    System.out.println("""
        === OPERATOR ARITMATIKA ===
        1.+
        2.-
        3.*
        4./
        5.%
        """);
        int a=q.nextInt();
    if (a==1) {
        System.out.println( tambah(s, e));
    }else if (a==2) {
       System.out.println( kurang(a, a));
    }else if (a==3) {
       System.out.println( kali(a, a));
    }else if (a==4) {
       System.out.println( bagi(a, a));
    }else if (a==5) {
       System.out.println( modulos(a, a));
    }else{
        System.out.println("OPERATOR TIDAK TERSEDIA");
    }
    q.close();
   }
}

import java.util.Scanner;

public class day89 {
    public static String nilai(int a) {
        if (a>=75) {
            return "===LULUS===";
        }else{
            return "===TIDAK LULUS===";
        }
    }
    public static void main(String[] args) {
        Scanner q= new Scanner(System.in);
        System.out.print("Masukkan nilai:");
        int nilai2=q.nextInt();
        System.out.printf("Status siswa dengan nilai :%d\n",nilai2);
        System.out.println("\t"+nilai(nilai2));
        q.close();
    }
    
}

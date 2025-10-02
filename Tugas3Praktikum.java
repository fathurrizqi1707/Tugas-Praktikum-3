import java.util.Scanner;

public class TugasPraktikum3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        double hasil = 0;
        boolean kondisi = true;
        double nilai1;
        int operator;
        
        while (kondisi) {
            operator = scan.nextInt(); // langsung baca operator tanpa print apapun
            
            if (operator == 0) {
                System.out.println("Hasil akhir: " + hasil);
                System.out.println("Kalkulator dimatikan");
                kondisi = false;
            }
            else if (operator >= 1 && operator <= 4) {
                nilai1 = scan.nextDouble();
                
                if (operator == 1) {
                    hasil += nilai1;
                } else if (operator == 2) {
                    hasil -= nilai1;
                } else if (operator == 3) {
                    hasil *= nilai1;
                } else if (operator == 4) {
                    hasil /= nilai1;
                }
            }
            else {
                System.out.println("Opsi tidak ditemukan");
            }
        }
    
    }
}

import java.util.Scanner;

public class tugas2new {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan golongan karyawan A/B/C: ");
        String inputGolongan = input.next();
        char golongan = inputGolongan.toUpperCase().charAt(0);
        
        System.out.print("Masukkan jumlah jam lembur: ");
        int jamLembur = input.nextInt();
        
        double gajiPokok = 0;
        
        if (golongan == 'A') {
            gajiPokok = 5000000;
        } else if (golongan == 'B') {
            gajiPokok = 6500000;
        } else if (golongan == 'C') {
            gajiPokok = 9500000;
        } else {
            System.out.println("Golongan tidak valid.");
            return;
        }
        
        double persentaseLembur = 0;
        
        if (jamLembur == 1) {
            persentaseLembur = 0.30;
        } else if (jamLembur == 2) {
            persentaseLembur = 0.32;
        } else if (jamLembur == 3) {
            persentaseLembur = 0.34;
        } else if (jamLembur == 4) {
            persentaseLembur = 0.36;
        } else if (jamLembur >= 5) {
            persentaseLembur = 0.38;
        } else if (jamLembur < 0) {
            System.out.println("Jam lembur tidak valid.");
            return;
        }
        
        double gajiLembur = jamLembur * persentaseLembur * gajiPokok;
        double totalPenghasilan = gajiPokok + gajiLembur;
        
        System.out.println("Gaji Golongan: Rp " + (long)gajiPokok);
        System.out.println("Gaji Lembur: Rp " + (long)gajiLembur);
        System.out.println("Jumlah penghasilan: Rp " + (long)totalPenghasilan);
    }
}

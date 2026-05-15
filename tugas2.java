import java.util.Scanner;
public class tugas2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan golongan karyawan A/B/C: ");
        String inputGolongan = input.next();
        char golongan = inputGolongan.toUpperCase().charAt(0);
        int gaji = 0;
        if (golongan == 'A' || golongan == 'a') {
            gaji = 5000000;
        } else if (golongan == 'B' || golongan == 'b') {
            gaji = 6500000;
        } else if (golongan == 'C' || golongan == 'c') {
            gaji = 9500000;
        } else {
            System.out.println("Golongan tidak valid.");
        }
        if (gaji > 0){
            System.out.println("Gaji karyawan: " + gaji);
        }
    }
}
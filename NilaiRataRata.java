import java.util.Scanner;

public class NilaiRataRata {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan jumlah siswa: ");
        int n = input.nextInt();

        double total = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Masukkan nilai siswa ke-" + i + ": ");
            double nilai = input.nextDouble();
            total += nilai;
        }

        double rata = total / n;
        System.out.println("Nilai rata-rata siswa = " + rata);
    }
}

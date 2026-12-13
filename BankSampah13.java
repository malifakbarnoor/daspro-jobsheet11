import java.util.Scanner;
public class BankSampah13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = sc.nextInt();

        double[] daftarSetoran = inputSetoran(n);

        tampilSetoran(daftarSetoran);

        double totalBerat = totalSetoran(daftarSetoran);
        System.out.println("\nTotal berat setoran seluruh nasabah: " + totalBerat + " kg");

        double hargaPerKg = 3000;
        System.out.println("\n--- Rincian Saldo Nasabah (Rp3.000/kg) ---");
        for (int i = 0; i < daftarSetoran.length; i++) {
            double saldo = hitungSaldo(daftarSetoran[i], hargaPerKg);
            System.out.println("Nasabah ke-" + (i + 1) + ": Rp" + saldo);
        }
        int indeksTerbanyak = nasabahTerbanyak(daftarSetoran);
        System.out.println("\nNasabah dengan setoran terbanyak adalah Nasabah ke-" + (indeksTerbanyak + 1) + " dengan berat " + daftarSetoran[indeksTerbanyak] + " kg.");
    }
    public static double[] inputSetoran(int n) {
        Scanner input = new Scanner(System.in);
        double[] dataSetoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah  ke-" + (i + 1) + " (kg) : ");
            dataSetoran[i] = input.nextDouble();
        }
        return dataSetoran;
    }
    public static void tampilSetoran (double[] setoran) {
         System.out.println("\n--- Daftar Berat Setoran Sampah ---");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": " + setoran[i] + " kg");
        }
    }
    public static double totalSetoran(double[] setoran) {
        double total = 0;
        for (int i = 0; i < setoran.length; i++) {
            total += setoran[i];
        }
        return total;
    }
    public static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }
    public static int nasabahTerbanyak(double[] setoran) {
        int indeksMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeksMax]) {
                indeksMax = i;
            }
        }
        return indeksMax;
    }

}

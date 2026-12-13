import java.util.Scanner;

public class RekapLaundry13 {

    public static void inputData(int[][] data, String[] layanan, int[] harga) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n=== INPUT DATA LAYANAN & BERAT CUCIAN ===");
        for (int i = 0; i < data.length; i++) {
            System.out.println("\nData Layanan ke-" + (i + 1));
            System.out.print("Nama layanan: ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg (Rp): ");
            harga[i] = sc.nextInt();

            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Berat Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = sc.nextInt();
            }
            sc.nextLine();
        }
    }

    public static void tampilTabel(int[][] data, String[] layanan, int[] harga) {
        System.out.println("\n=== REKAP BERAT CUCIAN (KG) ===");
        System.out.print("Layanan\t\tHarga/kg\t");
        for (int j = 0; j < data[0].length; j++) {
            System.out.print("Hari ke-" + (j + 1) + "\t");
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.print(layanan[i] + "\tRp" + harga[i] + "\t\t");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print(data[i][j] + "\t\t");
            }
            System.out.println();
        }
    }

    public static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    public static void layananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        int beratMax = totalPerLayanan(data, 0);

        for (int i = 1; i < data.length; i++) {
            int totalSekarang = totalPerLayanan(data, i);
            if (totalSekarang > beratMax) {
                beratMax = totalSekarang;
                idxMax = i;
            }
        }

        System.out.println("\nLayanan dengan total berat tertinggi: " + layanan[idxMax] + " (" + beratMax + " kg)");
    }

    public static int hariTersibuk(int[][] data) {
        int idxHariMax = 0;
        int totalHariMax = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }

            if (j == 0 || totalHari > totalHariMax) {
                totalHariMax = totalHari;
                idxHariMax = j;
            }
        }
        return idxHariMax;
    }

    public static void hitungPendapatan(int[][] data, String[] layanan, int[] harga) {
        int totalPendapatanSemua = 0;
        System.out.println("\n=== RINCIAN PENDAPATAN SELAMA " + data[0].length + " HARI ===");

        for (int i = 0; i < data.length; i++) {
            int beratLayanan = totalPerLayanan(data, i);
            int pendapatanLayanan = beratLayanan * harga[i];
            totalPendapatanSemua += pendapatanLayanan;

            System.out.println("- " + layanan[i] + " (" + beratLayanan + " kg x Rp" + harga[i] + "): Rp" + pendapatanLayanan);
        }

        System.out.println("Total Pendapatan Keseluruhan: Rp" + totalPendapatanSemua);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = sc.nextInt();

        String[] layanan = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];
        int[][] dataCucian = new int[jumlahLayanan][jumlahHari];

        inputData(dataCucian, layanan, harga);
        tampilTabel(dataCucian, layanan, harga);

        System.out.println("\n=== TOTAL BERAT PER LAYANAN ===");
        for (int i = 0; i < layanan.length; i++) {
            int total = totalPerLayanan(dataCucian, i);
            System.out.println("- " + layanan[i] + ": " + total + " kg");
        }

        layananTertinggi(dataCucian, layanan);

        int idxSibuk = hariTersibuk(dataCucian);
        System.out.println("Hari tersibuk adalah Hari ke-" + (idxSibuk + 1) + " (indeks ke-" + idxSibuk + ").");

        hitungPendapatan(dataCucian, layanan, harga);
    }
}
import java.util.Scanner;

public class RekapLaundry13 {

    public static void inputData(int[][] data, String[] layanan, String[] hari) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== INPUT DATA BERAT CUCIAN (KG) ===");
        for (int i = 0; i < data.length; i++) {
            System.out.println("\nLayanan: " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Berat hari " + hari[j] + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    public static void tampilTabel(int[][] data, String[] layanan, int[] harga, String[] hari) {
        System.out.println("\n=== REKAP BERAT CUCIAN (KG) ===");
        System.out.print("Layanan\t\tHarga/kg\t");
        for (int j = 0; j < hari.length; j++) {
            System.out.print(hari[j] + "\t");
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.print(layanan[i] + "\tRp" + harga[i] + "\t\t");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print(data[i][j] + "\t");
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
        System.out.println("\n=== RINCIAN PENDAPATAN SELAMA 6 HARI ===");

        for (int i = 0; i < data.length; i++) {
            int beratLayanan = totalPerLayanan(data, i);
            int pendapatanLayanan = beratLayanan * harga[i];
            totalPendapatanSemua += pendapatanLayanan;

            System.out.println("- " + layanan[i] + " (" + beratLayanan + " kg x Rp" + harga[i] + "): Rp" + pendapatanLayanan);
        }

        System.out.println("Total Pendapatan Keseluruhan: Rp" + totalPendapatanSemua);
    }

    public static void main(String[] args) {
        String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        int[] harga = {6000, 8000, 5000, 12000};
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

        int[][] dataCucian = new int[4][6];

        inputData(dataCucian, layanan, hari);
        tampilTabel(dataCucian, layanan, harga, hari);

        System.out.println("\n=== TOTAL BERAT PER LAYANAN ===");
        for (int i = 0; i < layanan.length; i++) {
            int total = totalPerLayanan(dataCucian, i);
            System.out.println("- " + layanan[i] + ": " + total + " kg");
        }

        layananTertinggi(dataCucian, layanan);

        int idxSibuk = hariTersibuk(dataCucian);
        System.out.println("Hari tersibuk adalah hari " + hari[idxSibuk] + ".");

        hitungPendapatan(dataCucian, layanan, harga);
    }
}

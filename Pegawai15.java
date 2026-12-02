import java.util.Scanner;
public class Pegawai15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String rekap = "";

        System.out.print("Input Pegawai : ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        int[][] Pegawai = new int[jumlahPegawai][5];
        for (int i = 0; i < Pegawai.length; i++) {
            System.out.print("Nama : ");
            String nama = sc.nextLine();
            int total = 0;
            String status;
            int jamKerjaTerbanyak = -1;
            int jamKerja;
            rekap +="=="+nama+"==\n";
            for (int j = 0; j < Pegawai[i].length; j++) {
                System.out.print("Input jam kerja hari ke-"+(j+1)+" : ");
                jamKerja = sc.nextInt();
                sc.nextLine();
                while (jamKerja < 0 || jamKerja > 12) {
                    System.out.print("Jam Kerja Tidak Valid, Ulangi !");
                    System.out.print("Input jam kerja : ");
                    jamKerja = sc.nextInt();
                }
                Pegawai[i][j]= jamKerja;
                total += jamKerja;
            }
            jamKerjaTerbanyak = cariJamTerbanyak(Pegawai[i]);
            status = tentukanStatus(total);

            rekap +="Total jam kerja : " + total + "\n";
            rekap += "Jam kerja terbanyak : " + jamKerjaTerbanyak + "\n";
            rekap += "Status : " + status + "\n";
            System.out.println();

        }
        System.out.println(rekap);

        int totalTertinggi = -1;
        int hariTertinggi = 0;

        System.out.println("Total jam kerja setiap hari : ");

        for (int j = 0; j < 5; j++) {
            int totalHari = 0;

            for (int i = 0; i < jumlahPegawai; i++) {
                totalHari += Pegawai[i][j];
            }

            System.out.println("Total hari ke-" + (j+1) + " : " + totalHari);

            if (totalHari > totalTertinggi) {
                totalTertinggi = totalHari;
                hariTertinggi = j + 1;
            }
        }

        System.out.println("Hari dengan total jam kerja tertinggi adalah hari ke-"
                + hariTertinggi + " dengan total " + totalTertinggi + " jam");

        sc.close();
    }

    public static String tentukanStatus(int total){
        if (total > 40){
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static int cariJamTerbanyak(int[] jamKerja){
        int terbesar = jamKerja[0];

        for (int i = 0; i < jamKerja.length; i++) {
            if (jamKerja[i] > terbesar) {
                terbesar = jamKerja[i];
            }
        }
        return  terbesar;
    }
}

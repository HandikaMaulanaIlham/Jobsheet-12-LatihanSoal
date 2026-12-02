import java.util.Scanner;

public class NilaiMhs15 {
    public static double hitungNilaiAKhir(double kuis, double uts, double uas, double rataTugas){
        return 0.35*kuis + 0.15*uts + 0.3*uas + 0.2*rataTugas;
    }
    public static String tentukanStatus(double rata){
        if (rata > 50){
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nama, status;
        double kuis, uts, uas, rataTugas, na;
        double total;
        int i, jumlah, lulus, tidaklulus;
        char lagi;

        jumlah = 0;
        lulus = 0;
        tidaklulus = 0;

        do{
            System.out.print("Nama : ");
            nama = sc.nextLine();

            do{
                System.out.print("Input Nilai Kuis : ");
                kuis = sc.nextDouble();
                if (kuis < 0 || kuis > 100){
                    System.out.println("Nilai tidak valid, ulangi !");
                }
            } while(kuis < 0 || kuis > 100);

            do{
                System.out.print("Input Nilai uts : ");
                uts = sc.nextDouble();
                if (uts < 0 || uts > 100){
                    System.out.println("Nilai tidak valid, ulangi !");
                }
            } while(uts < 0 || uts > 100);

            do{
                System.out.print("Input Nilai uas : ");
                uas = sc.nextDouble();
                if (uas < 0 || uas > 100){
                    System.out.println("Nilai tidak valid, ulangi !");
                }
            } while(uas < 0 || uas > 100);

            total = 0;
            double[] tugas = new double[5];

            for(i = 0; i < tugas.length; i++){
                do{
                    System.out.print("Input nilai tugas ke-"+ (i+1) + " : ");
                    tugas[i] = sc.nextDouble();
                    if (tugas[i] < 0 || tugas[i] > 100){
                        System.out.println("Nilai Tidak Valid, ulangi !");
                    }
                } while(tugas[i] < 0 || tugas[i] > 100);
                total += tugas[i];
            }
            rataTugas = total / 5;
            na = hitungNilaiAKhir(kuis,uts, uas, rataTugas);
            status = tentukanStatus(rataTugas);
            System.out.println("Nama Mahasiswa : " + nama);
            System.out.println("Nilai Mahasiswa : " + na);
            System.out.println(status);
            jumlah++;
            if (status == "LULUS") {
                lulus++;
            } else {
                tidaklulus++;
            }
            System.out.print("Tambah Mahasiswa ? (y/t) : ");
            lagi = sc.next().charAt(0);
            sc.nextLine();
        } while ( lagi == 'y');
        System.out.println("Jumlah Mahasiswa : " + jumlah);
        System.out.println("Jumlah Mahasiswa Lulus : " + lulus);
        System.out.println("Jumlah Mahasiswa Tidak Lulus : " + tidaklulus);
        sc.close();
    }
}

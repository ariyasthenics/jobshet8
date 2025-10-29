import java.util.Scanner;

public class NilaiKelompok16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nilai;
        float ratanilai, totalnilai;
        float tertinggi = 0;
        int kelompokTertinggi = 0;

        int i = 1;
        while (i <= 6) {
            System.out.println("Kelompok " + i);
            totalnilai = 0;

            for (int j = 1; j <= 5; j++) {
                System.out.print("Nilai dari Kelompok Penilai " + j + ": ");
                nilai = sc.nextInt();
                totalnilai += nilai;
            }
            ratanilai = totalnilai / 5;
            System.out.println("Kelompok " + i + ": nilai rata-rata = " + ratanilai);
            System.out.println();
            if (ratanilai > tertinggi) {
                tertinggi = ratanilai;
                kelompokTertinggi = i;
            }
            i++; 
        }
        System.out.println("Kelompok tertinggi adalah " + kelompokTertinggi + " dengan nilai rata-rata " + tertinggi);

    }
}

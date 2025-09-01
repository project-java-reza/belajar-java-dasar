import java.util.Scanner;

public class JobVacation {
    public static void main(String[] args) {
        // Deklarasi variable yang diperlukan.
        // Variable untuk kebutuhan input user data ada : umur, pengalaman, penampilan, lulusan, nama, jenisKelamin
        int umur, pengalaman;
        double penampilan;
        String lulusan, nama, jenisKelamin;
        // Variable untuk kebutuhan pengecekan setiap kriteria koordinator dan admin : reqKoor1, reqKoor2, reqAdmin1, reqAdmin2
        boolean reqKoor1, reqKoor2, reqAdmin1, reqAdmin2;
        // Variable untuk kebutuhan kelulusan untuk setiap posisi koordinator dan admin : isPassingKoor, isPassingAdmin
        boolean isPassingKoor, isPassingAdmin;
        Scanner input = new Scanner(System.in);

        // Buat output Text yang dibutuhkan
        System.out.println("Selamat datang di PT. Secret Semut 79");
        System.out.println("=====================================\n");
        System.out.println("Silahkan input Data Anda");
        System.out.println("Nama : ");
        nama = input.next();

        System.out.println("Umur : ");
        umur = input.nextInt();

        System.out.println("Jenis Kelamin (Pria/Wanita) : ");
        jenisKelamin = input.next();

        System.out.println("Lulusan (SMK/D3/S1) : ");
        lulusan = input.next();

        System.out.println("Pengalaman : ");
        pengalaman = input.nextInt();

        System.out.println("Penampilan : ");
        penampilan = input.nextDouble();

        // Pengecekan data untuk persyaratan Koordinator
        /*
        *1. Persyaratan Coordinator :
            Criteria 1
            - Pria
            - Umur minimal 21 tahun dan maksimal 30 tahun.
            - Lulusan SMK/D3
            - Memiliki pengalaman minimal 2 tahun.
            Atau
           Criteria 2
            - Pria
            - Umur 30 tahun keatas
            - Lulusan S1
            - Memiliki pengalaman minimal 5 tahun.
        * */

        // Persyaratan Koordinator 1
        reqKoor1 = jenisKelamin.equalsIgnoreCase("Pria") && umur >= 21 && umur <= 30 && (lulusan.equalsIgnoreCase("SMK") || lulusan.equalsIgnoreCase("D3")) && pengalaman >= 2;

        // Persyaratan Koordinator 2
        reqKoor2 = jenisKelamin.equalsIgnoreCase("Pria") && umur > 30 && lulusan.equalsIgnoreCase("S1") && pengalaman >= 5;

        // Hasil dari Koordinator
        isPassingKoor = reqKoor1 || reqKoor2;

        // Pengecekan data untuk Persyaratan Admin
        /*
         *2. Persyaratan Admin :
            Criteria 1
            - Wanita
            - Umur minimal 20 tahun dan maksimal 25 tahun.
            - Lulusan D3
            - Memiliki penampilan yang menarik atau pengalaman minimal 1 tahun.
            Atau
           Criteria 2
            - Wanita
            - Umur diatas 25 tahun
            - Lulusan S1
            - Memiliki Penampilan yang menarik.
            - Memiliki Pengalaman minimal 5 tahun
         * */

        // Persyaratan Admin 1
        reqAdmin1 = jenisKelamin.equalsIgnoreCase("Wanita") && umur >= 20 && umur <= 25 && lulusan.equalsIgnoreCase("D3") && (penampilan >= 8.5 || pengalaman >= 1);

        // Persyaratan Admin 2
        reqAdmin2 = jenisKelamin.equalsIgnoreCase("Wanita") && umur > 25 && lulusan.equalsIgnoreCase("S1") && penampilan >= 8.5 && pengalaman >= 5;

        // Hasil dari Admin
        isPassingAdmin = reqAdmin1 || reqAdmin2;

        // Membuat Output Text Hasil
        System.out.println();
        System.out.println(nama + ", Terima kasih sudah mengikuti Lowongan Kerja di PT. Secret Semut 79.\n");
        System.out.println("Berikut adalah hasil dari Rekrutment untuk Koordinator dan Admin :");
        System.out.println("Hasil kelulusan untuk Koordinator :" + isPassingKoor);
        System.out.println("Hasil kelulusan untuk Admin:" + isPassingAdmin);
    }
}

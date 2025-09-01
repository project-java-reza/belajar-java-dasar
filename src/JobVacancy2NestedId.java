import java.util.Scanner;

public class JobVacancy2NestedId {
    public static void main(String[] args) {
        // Deklarasi variable yang diperlukan
        int umur, pengalaman;
        double penampilan;
        String lulusan, nama, jenisKelamin, posisi, hasil;
        boolean reqKoor1, reqKoor2, reqAdmin1, reqAdmin2, reqAdmin3, reqSpv1, reqSpv2;

        Scanner input = new Scanner(System.in);

        // Output Text untuk kebutuhan Data Input User
        System.out.println("Selamat datang di PT. Secret Semut 79");
        System.out.println("====================================\n");

        System.out.println("Silahkan input data anda: ");

        System.out.println("Nama : ");
        nama = input.next();

        System.out.println("Umur : ");
        umur = input.nextInt();

        System.out.println("Jenis Kelamin (Pria/Wanita) : ");
        jenisKelamin = input.next();

        System.out.println("Lulusan (SMK/D3/S1) : ");
        lulusan = input.next();

        System.out.println("Pengalaman (Tahun) : ");
        pengalaman = input.nextInt();

        System.out.println("Penampilan (1 s.d 10 : ");
        penampilan = input.nextInt();

        System.out.println("Posisi yang Dilamar (SPV, Admin, atau Koordinator) : ");
        posisi = input.next();

        // Kondisi if untuk menentukan Posisi yang Dipilih
        if (posisi.equalsIgnoreCase("Koordinator")) {
            // membuat kondisi setiap kriteria koordinator
            reqKoor1 = jenisKelamin.equalsIgnoreCase("Pria") && umur >= 21 && umur <= 30 && (lulusan.equalsIgnoreCase("SMK") || lulusan.equalsIgnoreCase("D3") && pengalaman >= 2);
            reqKoor2 = jenisKelamin.equalsIgnoreCase("Pria") && umur > 30 && lulusan.equalsIgnoreCase("S1") && pengalaman >= 5;

            // kondisi if untuk menentukan hasil kelulusan posisi koordinator
            if (reqKoor1 || reqKoor2) {
                hasil = "Selamat, " + nama + ".\nAnda memenuhi syarat untuk sebagai " + posisi + ". dan akan masuk ke tahap selanjutnya.";
            } else {
                hasil = "Maaf, " + nama + ".\nAnda tidak memenuhi syarat sebagai " + posisi + ". dan tidak akan masuk ke tahap selanjutnya";
            }
        } else if (posisi.equalsIgnoreCase("Admin")) {
            // membuat kondisi setiap kriteria Admin
            reqAdmin1 = jenisKelamin.equalsIgnoreCase("Wanita") && umur >= 20 && umur <= 25 && lulusan.equalsIgnoreCase("D3") && (penampilan >= 8.5 || pengalaman >= 1);
            reqAdmin2 = jenisKelamin.equalsIgnoreCase("Wanita") && umur >= 25 && lulusan.equalsIgnoreCase("S1") && penampilan >= 8.5 && pengalaman >= 3;
            reqAdmin3 = jenisKelamin.equalsIgnoreCase("Pria") && umur >= 20 && umur <= 30 && penampilan >= 8.5 && (lulusan.equalsIgnoreCase("D3") || lulusan.equalsIgnoreCase("S1")) && pengalaman >= 2;

            // kondisi if untuk menentukan hasil kelulusan posisi admin
            if (reqAdmin1 || reqAdmin2 || reqAdmin3) {
                hasil = "Selamat, " + nama + ".\nAnda memenuhi syarat sebagai " + posisi + ". dan akan masuk ke tahap selanjutnya.";
            } else {
                hasil = "Maaf, " + nama + ".\nAnda tidak memenuhi syarat sebagai" + posisi + ". dan tidak akan masuk ke tahap selanjutnya.";
            }
        } else if (posisi.equalsIgnoreCase("SPV")) {
            // membuat kondisi setiap kriteria SPV
            reqSpv1 = umur >= 23 && umur <= 30 && lulusan.equalsIgnoreCase("S1") && pengalaman > 1;
            reqSpv2 = umur >= 25 && umur <= 35 && lulusan.equalsIgnoreCase("D3") && pengalaman > 4;

            // kondisi if untuk menentukan hasil kelulusan dari posisi SPV
            if (reqSpv1 || reqSpv2) {
                hasil = "Selamat, " + nama + ".\nAnda memenuhi syarat sebagai " + posisi + ". dan akan masuk ke tahap selanjutnya.";
            } else {
                hasil = "Maaf, " + nama + ".\nAnda tidak memenuhi syarat sebagai" + posisi + ". dan tidak akan masuk ke tahap selanjutnya.";
            }
        } else {
            // hasil ketika posisi yang dimasukan tidak sesuai atau tidak ada.
            hasil = "Maaf Posisi yang anda cari tidak tersedia.";
        }

        System.out.println();
        System.out.println(nama + ", Terima kasih sudah mengikuti seleksi lowongan kerja di PT. Secret Semut 79.\n");
        System.out.println("Berikut adalah hasil dari rekrutmen untuk posisi " + posisi + " :");
        System.out.println(hasil);
    }
}

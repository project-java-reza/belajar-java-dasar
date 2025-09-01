import java.util.Scanner;

public class BooleanPassingGradeSMKPadepokan79 {
    public static void main(String[] args) {
        int bhsIndonesia, bhsInggris, matematika, ipa; // Variable untuk menyimpan Nilai Ujian.
        int passingGradeSMK, passingGradeSastra, passingGradeTIK; //Variable untuk menyimpan nilai syarat kelulusan.
        boolean isPassingTIK, isPassingSastra, isPassingSMK;  // Variable bertipe boolean untuk menyimpan hasil kelulusan.
        double averageUjian, averageBahasa;

        Scanner input = new Scanner(System.in);

        passingGradeSMK = 73;
        passingGradeSastra = 75;
        passingGradeTIK = 80;

        System.out.print("Masukkan nilai ujian Matematika: ");
        matematika = input.nextInt();

        System.out.print("Masukkan nilai ujian Bahasa Indonesia: ");
        bhsIndonesia = input.nextInt();

        System.out.print("Masukkan nilai ujian Bahasa Inggris: ");
        bhsInggris = input.nextInt();

        System.out.print("Masukkan nilai ujian IPA: ");
        ipa = input.nextInt();

        // Menghitung rata - rata nilai ujian
        averageUjian = (matematika + bhsIndonesia + bhsInggris + ipa) / 4;

        // Menghitung rata - rata nilai bahasa
        averageBahasa = (bhsIndonesia + bhsInggris) / 2;

        // Membuat boolean expression untuk menentukan kelulusan

        // Menentukan kelulusan masuk SMK
        isPassingSMK = averageUjian >= passingGradeSMK;

        // Menentukan kelulusan masuk Jurusan Sastra
        isPassingSastra = averageBahasa >= passingGradeSastra;

        // Menentukan kelulusan masuk Jurusan Teknik Komputer Jaringan
        isPassingTIK = matematika > passingGradeTIK;

        System.out.println("\n\nHasil dari Simulasi untuk Persyaratan Penerimaan Calon Siswa di SMK Padepokan 79 adalah sebagai berikut :");
        System.out.println("===================================================================");
        System.out.println("Apakah anda memenuhi Syarat untuk masuk ke SMK Padepokan 79 : " + isPassingSMK);
        System.out.println("Apakah anda memenuhi Syarat untuk masuk ke Jurusan Sastra :" + isPassingSastra);
        System.out.println("Apakah anda memenuhi Syarat untuk masuk ke Jurusan Teknik Komputer Jaringan :" + isPassingTIK);

    }
}

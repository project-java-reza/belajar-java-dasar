import java.util.Scanner;

public class HonorificTitleNestedIf {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String title, namaDepan, namaBelakang, jenisKelamin;
        int umur;

        System.out.println("Nama Depan: ");
        namaDepan = input.next();

        System.out.println("Nama Belakang: ");
        namaBelakang = input.next();

        System.out.println("Umur : ");
        umur = input.nextInt();

        System.out.println("Jenis Kelamin (Pria/Wanita) : ");
        jenisKelamin = input.next();

        if (umur < 20) {
            title = namaDepan;
        } else {
            if (jenisKelamin.equals("Wanita")) {
                System.out.println("Apakah anda sudah menikah ? (Ya/Tidak) ");
                String status = input.next();
                if (status.equals("Ya")) {
                    title = "Mrs. ";
                } else {
                    title = "Ms. ";
                }
            } else {
                title = "Mr. ";
            }
        }

        System.out.println("\nHello " + title + " " + namaBelakang);
    }
}

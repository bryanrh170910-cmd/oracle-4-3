package soal1_segitiga;

import java.util.Scanner;

public class SegitigaTester {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Membaca input alas dan tinggi dari pengguna
        System.out.print("Masukkan panjang alas segitiga (b): ");
        double alas = scanner.nextDouble();

        System.out.print("Masukkan tinggi segitiga (h): ");
        double tinggi = scanner.nextDouble();

        // Membuat objek Segitiga dan menampilkan hasil luas
        Segitiga segitiga = new Segitiga(alas, tinggi);
        System.out.println("Luas segitiga adalah: " + segitiga.hitungLuas());

        scanner.close();
    }
}

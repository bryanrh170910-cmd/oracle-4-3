package soal3_busvan;

import java.util.Scanner;

public class TransportasiSekolahTester {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Membaca jumlah orang yang mendaftar perjalanan sekolah
        System.out.print("Masukkan jumlah orang yang mendaftar: ");
        int jumlahOrang = scanner.nextInt();

        // Membuat objek TransportasiSekolah dan mencetak hasil perhitungan
        TransportasiSekolah perjalanan = new TransportasiSekolah(jumlahOrang);
        System.out.println("Jumlah bus yang diperlukan: " + perjalanan.hitungJumlahBus());
        System.out.println("Total jumlah orang yang harus naik van: " + perjalanan.hitungPenumpangVan());

        scanner.close();
    }
}

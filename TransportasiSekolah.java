package soal3_busvan;

public class TransportasiSekolah {
    public static final int KAPASITAS_BUS = 45;
    private int jumlahPendaftar;

    // Constructor default
    public TransportasiSekolah() {
        this.jumlahPendaftar = 0;
    }

    // Constructor dengan parameter
    public TransportasiSekolah(int jumlahPendaftar) {
        this.jumlahPendaftar = jumlahPendaftar;
    }

    // Getter dan Setter
    public int getJumlahPendaftar() {
        return jumlahPendaftar;
    }

    public void setJumlahPendaftar(int jumlahPendaftar) {
        this.jumlahPendaftar = jumlahPendaftar;
    }

    // Menghitung jumlah bus penuh menggunakan pembagian integer
    public int hitungJumlahBus() {
        return jumlahPendaftar / KAPASITAS_BUS;
    }

    // Menghitung sisa penumpang yang naik van menggunakan operator modulo
    public int hitungPenumpangVan() {
        return jumlahPendaftar % KAPASITAS_BUS;
    }
}

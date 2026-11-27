package soal1_segitiga;

public class Segitiga {
    private double alas;
    private double tinggi;

    // Constructor default
    public Segitiga() {
        this.alas = 0.0;
        this.tinggi = 0.0;
    }

    // Constructor dengan parameter
    public Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    // Getter dan Setter
    public double getAlas() {
        return alas;
    }

    public void setAlas(double alas) {
        this.alas = alas;
    }

    public double getTinggi() {
        return tinggi;
    }

    public void setTinggi(double tinggi) {
        this.tinggi = tinggi;
    }

    // Method menghitung luas segitiga: A = (1/2) * b * h
    public double hitungLuas() {
        return 0.5 * alas * tinggi;
    }
}

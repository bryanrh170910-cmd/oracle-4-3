package soal2_math;

public class RumusMatematikaTester {
    public static void main(String[] args) {
        // Inisialisasi nilai contoh yang valid untuk seluruh operasi akar dan pembagian
        double x = 5.0;
        double y = 2.0;
        double z = 10.0;

        RumusMatematika rumus = new RumusMatematika(x, y, z);

        System.out.println("Nilai variabel: x = " + rumus.getX() + ", y = " + rumus.getY() + ", z = " + rumus.getZ());
        System.out.println("a = " + rumus.hitungA());
        System.out.println("b = " + rumus.hitungB());
        System.out.println("c = " + rumus.hitungC());
        System.out.println("d = " + rumus.hitungD());
        System.out.println("e = " + rumus.hitungE());
        System.out.println("f = " + rumus.hitungF());
    }
}

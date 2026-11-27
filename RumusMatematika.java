package soal2_math;

public class RumusMatematika {
    private double x;
    private double y;
    private double z;

    // Constructor default
    public RumusMatematika() {
        this.x = 0.0;
        this.y = 0.0;
        this.z = 0.0;
    }

    // Constructor dengan parameter
    public RumusMatematika(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    // Getter dan Setter
    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getZ() {
        return z;
    }

    public void setZ(double z) {
        this.z = z;
    }

    // a. a = akar(x^5 - 6) / 4
    public double hitungA() {
        return Math.sqrt(Math.pow(x, 5) - 6) / 4.0;
    }

    // b. b = x^y - 6^x
    public double hitungB() {
        return Math.pow(x, y) - Math.pow(6, x);
    }

    // c. c = 4 * cos(z / 5) - sin(x^2)
    public double hitungC() {
        return 4 * Math.cos(z / 5.0) - Math.sin(Math.pow(x, 2));
    }

    // d. d = x^4 - akar(6x - y^3)
    public double hitungD() {
        return Math.pow(x, 4) - Math.sqrt(6 * x - Math.pow(y, 3));
    }

    // e. e = 1 / (y - 1 / (x - 2^y))
    public double hitungE() {
        return 1.0 / (y - 1.0 / (x - Math.pow(2, y)));
    }

    // f. f = 7 * (cos(akar(5 - sin(akar(3x - 4)))))
    public double hitungF() {
        return 7 * (Math.cos(Math.sqrt(5 - Math.sin(Math.sqrt(3 * x - 4)))));
    }
}

package soal4_boolean;

public class EvaluasiBoolean {
    private int i;
    private int j;

    // Constructor default sesuai nilai pada modul
    public EvaluasiBoolean() {
        this.i = 5;
        this.j = 6;
    }

    // Constructor dengan parameter
    public EvaluasiBoolean(int i, int j) {
        this.i = i;
        this.j = j;
    }

    // Getter dan Setter
    public int getI() {
        return i;
    }

    public void setI(int i) {
        this.i = i;
    }

    public int getJ() {
        return j;
    }

    public void setJ(int j) {
        this.j = j;
    }

    // Menjalankan seluruh evaluasi ekspresi boolean sesuai urutan pada modul
    public void jalankanEvaluasi() {
        boolean true_false;

        true_false = (j < 5);
        System.out.println("1. (j < 5)                          : " + true_false);

        true_false = (j > 3);
        System.out.println("2. (j > 3)                          : " + true_false);

        true_false = (j < i);
        System.out.println("3. (j < i)                          : " + true_false);

        true_false = (i < 5);
        System.out.println("4. (i < 5)                          : " + true_false);

        true_false = (j <= 5);
        System.out.println("5. (j <= 5)                         : " + true_false);

        true_false = (6 < 6);
        System.out.println("6. (6 < 6)                          : " + true_false);

        true_false = (i != j);
        System.out.println("7. (i != j)                         : " + true_false);

        true_false = (i == j || i < 50);
        System.out.println("8. (i == j || i < 50)               : " + true_false);

        true_false = (i == j && i < 50);
        System.out.println("9. (i == j && i < 50)               : " + true_false);

        true_false = (i > j || true_false && j >= 4);
        System.out.println("10. (i > j || true_false && j >= 4) : " + true_false);

        true_false = (!(i < 2 && j == 5));
        System.out.println("11. (!(i < 2 && j == 5))            : " + true_false);

        true_false = !true_false;
        System.out.println("12. !true_false                     : " + true_false);
    }
}

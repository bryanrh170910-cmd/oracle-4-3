package soal4_boolean;

public class EvaluasiBooleanTester {
    public static void main(String[] args) {
        // Inisialisasi objek dengan nilai default i = 5 dan j = 6
        EvaluasiBoolean evaluasi = new EvaluasiBoolean();
        System.out.println("Nilai awal: i = " + evaluasi.getI() + ", j = " + evaluasi.getJ());
        evaluasi.jalankanEvaluasi();
    }
}

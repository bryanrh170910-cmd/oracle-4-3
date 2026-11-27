# Oracle Academy Java Fundamentals - 4-3: Tipe Data dan Operator

Repositori ini berisi penyelesaian lengkap lembar kerja aktivitas latihan **Java Fundamentals 4-3: Tipe Data dan Operator** dari Oracle Academy, mencakup bagian Kosakata, Jawaban Teori dan Konseptual, serta implementasi kode program dalam bahasa Java.

## Struktur Direktori Proyek

```text
oracle-java-4-3-tipe-data-operator/
├── README.md
└── src/
    ├── soal1_segitiga/
    │   ├── Segitiga.java
    │   └── SegitigaTester.java
    ├── soal2_math/
    │   ├── RumusMatematika.java
    │   └── RumusMatematikaTester.java
    ├── soal3_busvan/
    │   ├── TransportasiSekolah.java
    │   └── TransportasiSekolahTester.java
    └── soal4_boolean/
        ├── EvaluasiBoolean.java
        └── EvaluasiBooleanTester.java
```

---

## Bagian 1: Kosakata (Vocabulary)

Berikut adalah identifikasi istilah yang sesuai untuk setiap definisi pada lembar kerja:

| No | Istilah / Kata Kosakata | Definisi |
| :--- | :--- | :--- |
| 1 | `Variable` | Mekanisme penyimpanan primitif atau object bernama yang didefinisikan dalam sebuah program. Nilai yang ditetapkan mungkin atau mungkin tidak (konstanta) berubah. |
| 2 | `Operator Aritmatika` | Simbol yang digunakan untuk melakukan penjumlahan, pengurangan, perkalian, pembagian, dan aritmatika modular dalam expression dan rumus matematika. |
| 3 | `Tipe Data Primitif` | Kelompok tipe data Java yang tidak menggunakan kata kunci `new` saat dideklarasikan atau diinisialisasi. Tipe data ini menyimpan nilai di lokasi memori yang sama dengan nama variable. |
| 4 | `byte` | Tipe primitif Java terkecil (1 byte) yang dapat menyimpan nilai integer. |
| 5 | `long` | Tipe data ini (8 byte) merupakan tipe integer terbesar. |
| 6 | `Konvensi Penamaan` | Standar pemformatan dan penamaan yang diikuti oleh sebagian besar programmer. |
| 7 | `int` | Tipe data primitif Java ini (4 byte) dapat menyimpan nilai integer. |
| 8 | `double` | Tipe data primitif Java ini (8 byte) merupakan primitif terbesar yang dapat menyimpan nilai desimal. |
| 9 | `Inisialisasi` | Ketika sebuah variable ditetapkan nilainya untuk pertama kali. |
| 10 | `float` | Tipe data primitif Java ini (4 byte) dapat diinisialisasi dengan angka desimal yang diikuti huruf `f` (contoh: `float x = 3.5f;`). |
| 11 | `Literal` | Dapat berupa angka, teks, atau informasi lain yang mewakili sebuah nilai; digunakan untuk menginisialisasi tipe primitif. |
| 12 | `Deklarasi` | Sebuah pernyataan Java ketika sebuah variable didefinisikan tetapi belum tentu diberi nilai (contoh: `int x;`). |
| 13 | `Urutan Operasi (Precedence)` | Kata ini mendeskripsikan presedensi matematis yang dimiliki sebuah variable dalam sebuah program Java. |
| 14 | `char` | Sebuah tipe data primitif Java (2 byte) yang dapat menyimpan nilai karakter tunggal (contoh: `'a'`, `'#'`, atau `'X'`). |
| 15 | `Scope` | Digunakan untuk mendeskripsikan blok kode di mana sebuah variable berada dalam sebuah program. Sebuah blok kode ditandai dengan `{}`. |
| 16 | `Casting` | Proses modifikasi eksplisit satu tipe data menjadi tipe data yang berbeda. |
| 17 | `Truncation` | Sebuah konsep di mana sebuah angka selalu dibulatkan ke bawah ke integer terdekat. |
| 18 | `Operator Penugasan` | Tanda sama dengan `=` yang digunakan dalam pernyataan Java untuk menetapkan nilai ke sebuah variable. |
| 19 | `Konversi Tipe` | Proses modifikasi satu tipe data menjadi tipe data yang berbeda; dapat bersifat implisit maupun eksplisit. |
| 20 | `short` | Sebuah tipe data primitif Java (2 byte) yang menyimpan bilangan integer dalam rentang yang lebih pendek daripada `int`. |
| 21 | `boolean` | Sebuah tipe primitif Java satu-bit yang dapat menyimpan nilai `true` atau `false`. |

---

## Bagian 2: Coba dan Selesaikan (Teori dan Konsep)

### 1. Program Luas Segitiga
- **Rumus:** $A = \frac{1}{2} \times b \times h$
- **Implementasi:** Pada Java, ekspresi `1/2` menggunakan pembagian integer yang akan menghasilkan nilai `0` akibat truncation. Oleh karena itu, dalam kode program digunakan nilai literal desimal `0.5` (`0.5 * alas * tinggi`) agar hasil perhitungan akurat.
- **File Kode:** `src/soal1_segitiga/Segitiga.java` dan `src/soal1_segitiga/SegitigaTester.java`.

### 2. Penulisan Rumus Matematika Menggunakan `class Math`
Berikut adalah bentuk ekspresi Java untuk setiap rumus matematika:
- **a.** `a = Math.sqrt(Math.pow(x, 5) - 6) / 4.0;`
- **b.** `b = Math.pow(x, y) - Math.pow(6, x);`
- **c.** `c = 4 * Math.cos(z / 5.0) - Math.sin(Math.pow(x, 2));`
- **d.** `d = Math.pow(x, 4) - Math.sqrt(6 * x - Math.pow(y, 3));`
- **e.** `e = 1.0 / (y - 1.0 / (x - Math.pow(2, y)));`
- **f.** `f = 7 * (Math.cos(Math.sqrt(5 - Math.sin(Math.sqrt(3 * x - 4)))));`
- **File Kode:** `src/soal2_math/RumusMatematika.java` dan `src/soal2_math/RumusMatematikaTester.java`.

### 3. Perhitungan Bus dan Van Sekolah
- **Konsep:** Kapasitas satu bus adalah 45 orang. Untuk mengetahui jumlah bus yang terisi penuh, digunakan operasi pembagian bilangan bulat (`jumlahPendaftar / 45`). Untuk mengetahui sisa penumpang yang harus dialihkan ke van, digunakan operator modulo (`jumlahPendaftar % 45`).
- **File Kode:** `src/soal3_busvan/TransportasiSekolah.java` dan `src/soal3_busvan/TransportasiSekolahTester.java`.

### 4. Evaluasi Nilai Boolean
Diketahui nilai awal `int i = 5;` dan `int j = 6;`. Berikut adalah hasil evaluasi `true_false` secara berurutan:

1. `true_false = (j < 5);` -> **`false`** (karena 6 tidak lebih kecil dari 5)
2. `true_false = (j > 3);` -> **`true`** (karena 6 lebih besar dari 3)
3. `true_false = (j < i);` -> **`false`** (karena 6 tidak lebih kecil dari 5)
4. `true_false = (i < 5);` -> **`false`** (karena 5 tidak lebih kecil dari 5)
5. `true_false = (j <= 5);` -> **`false`** (karena 6 tidak lebih kecil atau sama dengan 5)
6. `true_false = (6 < 6);` -> **`false`** (karena 6 tidak lebih kecil dari 6)
7. `true_false = (i != j);` -> **`true`** (karena 5 tidak sama dengan 6)
8. `true_false = (i == j || i < 50);` -> **`true`** (`false || true` menghasilkan `true`)
9. `true_false = (i == j && i < 50);` -> **`false`** (`false && true` menghasilkan `false`)
10. `true_false = (i > j || true_false && j >= 4);` -> **`false`** (operator `&&` memiliki presedensi lebih tinggi daripada `||`; `false && true` bernilai `false`, kemudian `false || false` bernilai `false`)
11. `true_false = (!(i < 2 && j == 5));` -> **`true`** (ekspresi di dalam kurung bernilai `false && false` = `false`, lalu dinegasikan oleh `!` menjadi `true`)
12. `true_false = !true_false;` -> **`false`** (negasi dari nilai sebelumnya yaitu `true`)

- **File Kode:** `src/soal4_boolean/EvaluasiBoolean.java` dan `src/soal4_boolean/EvaluasiBooleanTester.java`.

### 5. Penjelasan Mengapa Deklarasi Variabel Salah (Aturan Sintaks Java)
Dalam bahasa pemrograman Java, sebuah deklarasi variabel dianggap salah dan menyebabkan error kompilasi apabila melanggar aturan sintaks berikut:
1. **Diawali dengan angka:** Nama variabel tidak boleh dimulai dengan digit angka (contoh salah: `int 1jumlah;`).
2. **Menggunakan kata kunci tercadang (Reserved Keywords):** Kata kunci bawaan Java seperti `class`, `int`, `public`, `static`, atau `void` tidak dapat digunakan sebagai nama variabel.
3. **Mengandung spasi atau karakter ilegal:** Nama variabel hanya boleh terdiri dari huruf, angka, garis bawah (`_`), dan tanda dolar (`$`). Penggunaan spasi atau tanda hubung (contoh salah: `int jumlah siswa;` atau `int total-nilai;`) tidak diizinkan.
4. **Ketidakcocokan tipe data saat inisialisasi:** Memberikan nilai literal yang tidak sesuai dengan tipe data yang dideklarasikan tanpa casting (contoh salah: `int angka = 10.5;` atau `boolean status = "true";`).

### 6. Penjelasan Pelanggaran Konvensi Penamaan Variabel (Java Naming Conventions)
Meskipun secara sintaks dapat di-compile, penulisan variabel berikut menyalahi standar konvensi penamaan (Naming Conventions) Java:
1. **Diawali dengan huruf kapital (PascalCase):** Variabel biasa seharusnya menggunakan format *camelCase* yang diawali huruf kecil (contoh: `jumlahSiswa`), bukan huruf kapital di awal (`JumlahSiswa`) yang dikhususkan untuk nama `Class`.
2. **Menggunakan huruf kapital seluruhnya (ALL_CAPS):** Penulisan dengan huruf besar semua (contoh: `MAKSIMAL_DATA`) hanya diperuntukkan bagi konstanta yang menggunakan kata kunci `final`, bukan variabel biasa yang nilainya dapat berubah.
3. **Menggunakan simbol `_` atau `$` pada variabel standar:** Meskipun valid secara aturan kompiler, memulai nama variabel dengan garis bawah (`_nilai`) atau tanda dolar (`$harga`) menyalahi standar gaya penulisan kode Java yang bersih.
4. **Nama variabel tidak deskriptif:** Menggunakan satu huruf acak (seperti `x` atau `a`) untuk menyimpan data bisnis atau entitas spesifik membuat kode sulit dibaca dan dipelihara.

---

## Panduan Kompilasi dan Eksekusi Program

Buka terminal atau command prompt, arahkan ke direktori root proyek (`oracle-java-4-3-tipe-data-operator`), lalu jalankan perintah berikut:

### 1. Kompilasi Seluruh File Java
```bash
mkdir -p bin
javac -d bin src/soal1_segitiga/*.java src/soal2_math/*.java src/soal3_busvan/*.java src/soal4_boolean/*.java
```

### 2. Menjalankan Masing-Masing Program
- **Menjalankan Soal 1 (Luas Segitiga):**
  ```bash
  java -cp bin soal1_segitiga.SegitigaTester
  ```
- **Menjalankan Soal 2 (Rumus Matematika):**
  ```bash
  java -cp bin soal2_math.RumusMatematikaTester
  ```
- **Menjalankan Soal 3 (Transportasi Bus dan Van):**
  ```bash
  java -cp bin soal3_busvan.TransportasiSekolahTester
  ```
- **Menjalankan Soal 4 (Evaluasi Boolean):**
  ```bash
  java -cp bin soal4_boolean.EvaluasiBooleanTester
  ```

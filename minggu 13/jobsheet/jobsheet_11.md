# JOBSHEET 11 - ARRAY 2 DIMENSI

**Identitas Mahasiswa:**
* **Nama:** Fahri Raihan Baldan
* **NIM:** 264107020067
* **Kelas / No. Presensi:** 1D/15

---

## 1: TUJUAN PRAKTIKUM

Berikut adalah tujuan pelaksanaan praktikum pada bab ini:

1. Mendeklarasikan, menginstansiasi, dan menginisialisasi array 2 dimensi dalam Java
2. Mengakses dan mengisi elemen array 2 dimensi menggunakan indeks baris dan kolom
3. Memproses array 2 dimensi dengan nested loop, baik for maupun foreach
4. Membuat array 2 dimensi dengan panjang baris yang berbeda (jagged array)
5. Menghitung nilai rata-rata per baris dan per kolom pada studi kasus nyata

---

## 2: HASIL PERCOBAAN & ANALISIS

### 2.1 Percobaan 1: Deklarasi, Inisialisasi, dan Menampilkan Array 2 Dimensi

Program menyimpan nama penonton bioskop mini (4 baris, 2 kolom kursi). File: `Bioskop<NoAbsen>.java`.

#### 2.1.1 Kode Program Java
```java
// tulis kode Bioskop<NoAbsen>.java di sini
```

#### 2.1.2 Hasil Running / Screenshot Output

![alt text](SS_P1.png)

#### 2.1.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Apakah pengisian elemen array harus dilakukan secara berurutan mulai dari indeks ke-0? Jelaskan!
  * **Jawab:**
* **Pertanyaan 2:** Mengapa terdapat `null` pada daftar nama penonton? Jelaskan dari sisi nilai default array.
  * **Jawab:**
* **Pertanyaan 3:** Lengkapi pengisian pada langkah 3 jika ada elemen yang belum terisi, lalu jalankan kembali program.
  * **Kode:**
    ```java
    // tulis kode di sini
    ```
    ![alt text](SS_P1_Q3.png)
* **Pertanyaan 4:** Tambahkan kode `penonton.length` dan `penonton[0..3].length` setelah langkah 4. Jelaskan fungsi `penonton.length` dan `penonton[0].length`!
  * **Screenshot:**

    ![alt text](SS_P1_Q4.png)
  * **Jawab:**
* **Pertanyaan 5:** Apakah `penonton[0].length`, `penonton[1].length`, `penonton[2].length`, dan `penonton[3].length` memiliki nilai yang sama? Mengapa?
  * **Jawab:**
* **Pertanyaan 6:** Modifikasi kode pertanyaan 4 untuk menampilkan panjang setiap baris menggunakan for loop. Compile, run, amati hasilnya.
  * **Screenshot:**

    ![alt text](SS_P1_Q6.png)
  * **Hasil pengamatan:**
* **Pertanyaan 7:** Modifikasi kode pertanyaan 5 untuk menampilkan panjang setiap baris menggunakan foreach loop. Compile, run, amati hasilnya.
  * **Screenshot:**

    ![alt text](SS_P1_Q7.png)
  * **Hasil pengamatan:**
* **Pertanyaan 8:** Tampilkan nama penonton pada baris ke-3 (indeks 2) menggunakan for loop.
  * **Screenshot:**

    ![alt text](SS_P1_Q8.png)
* **Pertanyaan 9:** Modifikasi pertanyaan 8 menjadi perulangan foreach.
  * **Screenshot:**

    ![alt text](SS_P1_Q9.png)
* **Pertanyaan 10:** Tampilkan nama penonton setiap baris menggunakan `String.join()`.
  * **Screenshot:**

    ![alt text](SS_P1_Q10.png)
* **Pertanyaan 11:** Menurut Anda, apa kekurangan dan kelebihan foreach loop dibandingkan for loop?
  * **Jawab:**
* **Pertanyaan 12:** Berapa indeks baris maksimal untuk array `penonton`? Dari mana nilai itu diperoleh?
  * **Jawab:**
* **Pertanyaan 13:** Berapa indeks kolom maksimal untuk array `penonton`? Apakah nilainya sama untuk setiap baris?
  * **Jawab:**
* **Pertanyaan 14:** Apa fungsi `String.join()`? Jelaskan parameter yang diterimanya.
  * **Jawab:**
* **Pertanyaan Diskusi:**
  * Jika menulis `penonton[1] = null;` lalu memanggil `penonton[1].length`, apa yang terjadi? Bandingkan dengan `penonton[1][0] = null;`. Jelaskan beda baris yang null dan elemen yang null.
    * **Jawab:**
  * Apakah `penonton.length` dapat berubah setelah array dibuat? Bagaimana jika ingin menambah baris? Diskusikan batasan array di Java.
    * **Jawab:**

---

### 2.2 Percobaan 2: Scanner dan Perulangan untuk Input dan Output Array 2 Dimensi

Data penonton dimasukkan lewat keyboard (nama, baris, kolom) dengan Scanner. File: `BioskopWithScanner<NoAbsen>.java`.

#### 2.2.1 Kode Program Java
```java
// tulis kode BioskopWithScanner<NoAbsen>.java di sini
```

#### 2.2.2 Hasil Running / Screenshot Output
Contoh sesi: Agus (1,2), Indah (2,1), Sonya (3,1), Fuady (3,2).

![alt text](SS_P2.png)

#### 2.2.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Apakah pengisian elemen array dari Scanner harus dilakukan secara berurutan mulai dari indeks ke-0? Jelaskan!
  * **Jawab:**
* **Pertanyaan 2:** Modifikasi program agar menampilkan menu: 1 Input data penonton, 2 Tampilkan daftar penonton, 3 Exit.
  * **Kode modifikasi:**
    ```java
    // tulis kode di sini
    ```
    ![alt text](SS_P2_Q2.png)
* **Pertanyaan 3:** Modifikasi program untuk menangani nomor baris atau kolom yang tidak tersedia (mis. baris 7 atau kolom 0).
  * **Kode modifikasi:**
    ```java
    // tulis kode di sini
    ```
    ![alt text](SS_P2_Q3.png)
* **Pertanyaan 4:** Pada menu 1, tampilkan peringatan jika kursi sudah terisi, lalu minta baris dan kolom kembali.
  * **Kode modifikasi:**
    ```java
    // tulis kode di sini
    ```
    ![alt text](SS_P2_Q4.png)
* **Pertanyaan 5:** Pada menu 2, jika kursi kosong (`null`), tampilkan `***` sebagai pengganti `null`.
  * **Kode modifikasi:**
    ```java
    // tulis kode di sini
    ```
    ![alt text](SS_P2_Q5.png)
* **Pertanyaan Diskusi:**
  * Jika pengguna mengetik huruf pada prompt baris, `nextInt()` melempar `InputMismatchException`. Bagaimana program seharusnya menangani kesalahan ini?
    * **Jawab:**
  * Jika jumlah baris dan kolom ditentukan pengguna saat program berjalan, bagian mana yang harus diubah? Mengapa array 2 dimensi tidak bisa diubah ukurannya setelah dibuat?
    * **Jawab:**

---

### 2.3 Percobaan 3: Array 2 Dimensi dengan Panjang Baris Berbeda

Membuat jagged array `myNumbers` (3 baris: 5, 3, dan 1 kolom). File: `Numbers<NoAbsen>.java`.

#### 2.3.1 Kode Program Java
```java
// tulis kode Numbers<NoAbsen>.java di sini
```

#### 2.3.2 Hasil Running / Screenshot Output

![alt text](SS_P3.png)

#### 2.3.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Apa fungsi `Arrays.toString()`?
  * **Jawab:**
* **Pertanyaan 2:** Ganti pemanggilan menjadi `Arrays.toString(myNumbers)`. Apa yang tampil? Jelaskan.
  * **Screenshot:**

    ![alt text](SS_P3_Q2.png)
  * **Jawab:**
* **Pertanyaan 3:** Jalankan `System.out.println(Arrays.deepToString(myNumbers));`. Bandingkan dengan Kode 16. Mengapa `deepToString()` diperlukan untuk array 2 dimensi?
  * **Screenshot:**

    ![alt text](SS_P3_Q3.png)
  * **Jawab:**
* **Pertanyaan 4:** Apa nilai default untuk elemen array bertipe `int`?
  * **Jawab:**
* **Pertanyaan 5:** Tampilkan panjang setiap baris `myNumbers`. Amati hasilnya.
  * **Screenshot:**

    ![alt text](SS_P3_Q5.png)
  * **Hasil pengamatan:**
* **Pertanyaan 6:** Apakah panjang array dapat dimodifikasi setelah diinstansiasi? Jelaskan.
  * **Jawab:**
* **Pertanyaan 7:** Jalankan `myNumbers[0] = new int[7];` lalu cetak `myNumbers.length` dan `myNumbers[0].length`. Bagian mana yang berubah? Mengapa?
  * **Screenshot:**

    ![alt text](SS_P3_Q7.png)
  * **Jawab:**
* **Pertanyaan Diskusi:**
  * Jalankan `int[][] salinan = myNumbers; salinan[0][0] = 99; System.out.println(myNumbers[0][0]);`. Mengapa nilai `myNumbers` ikut berubah? Apa bedanya dengan menyalin satu per satu?
    * **Jawab:**
  * Bagaimana kode penyalinan array 2 dimensi yang benar? Apakah `clone()` cukup?
    * **Jawab:**

---

### 2.4 Percobaan 4: Studi Kasus SIAKAD

Dosen memasukkan nilai tiga mata kuliah (Dasar Pemrograman, Matematika, CTPS) untuk 4 mahasiswa, lalu dihitung rata-rata per mahasiswa dan per mata kuliah. File: `SIAKAD<NoAbsen>.java`.

#### 2.4.1 Kode Program Java
```java
// tulis kode SIAKAD<NoAbsen>.java di sini
```

#### 2.4.2 Hasil Running / Screenshot Output

![alt text](SS_P4.png)

**Pengecekan manual rata-rata salah satu mata kuliah (checkpoint):**

#### 2.4.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Modifikasi program SIAKAD agar jumlah mahasiswa dan mata kuliah ditentukan saat program berjalan (semua perulangan memakai `length`).
  * **Kode modifikasi:**
    ```java
    // tulis kode di sini
    ```
    ![alt text](SS_P4_Q1.png)
* **Pertanyaan Diskusi:**
  * Pada Kode 20, `totalPerSiswa` dideklarasikan di dalam loop luar. Apa yang terjadi jika dipindah ke luar loop? Jelaskan dengan contoh nilai.
    * **Jawab:**
  * Jika ada nilai yang belum diisi (0 secara default), bagaimana pengaruhnya terhadap rata-rata? Perlukah program membedakan "belum diisi" dari "nilainya 0"?
    * **Jawab:**

---

## 3: TUGAS MANDIRI

- [ ] **Tugas Mandiri: Survei** - Implementasikan flowchart latihan survei pada slide Dasar Pemrograman (Teori) ke program Java. Data survei: 10 responden x 6 pertanyaan, jawaban 1 sampai 5. Program harus: (a) menyimpan hasil survei dalam array 2 dimensi; (b) menampilkan rata-rata setiap responden; (c) menampilkan rata-rata setiap pertanyaan; (d) menampilkan rata-rata keseluruhan. Gunakan konstanta (mis. `final int JUMLAH_RESPONDEN = 10;`).

### 3.1 Implementasi Kode Tugas
```java
// tulis kode Tugas Mandiri di sini
```
![alt text](SS_Tugas.png)

---

## 4: REFLEKSI

* **Refleksi 1:** Sebutkan dua situasi nyata yang cocok dimodelkan dengan array 2 dimensi, dan jelaskan apa yang menjadi baris serta kolomnya.
  * **Jawab:**
* **Refleksi 2:** Apa perbedaan utama antara array 2 dimensi persegi dan jagged array? Berikan satu contoh penggunaan untuk masing-masing.
  * **Jawab:**
* **Refleksi 3:** Di bagian mana pada jobsheet ini Anda paling sering melakukan kesalahan indeks? Bagaimana cara mencegahnya?
  * **Jawab:**

---

## 5: KESIMPULAN

(Tulis kesimpulan Anda tentang array 2 dimensi di sini.)

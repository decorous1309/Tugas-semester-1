# JOBSHEET 9 - ARRAY 1 DIMENSI

**Identitas Mahasiswa:**
* **Nama:** Fahri Raihan Baldan
* **NIM:** 264107020067
* **Kelas / No. Presensi:** 1D/15

---

## 1: TUJUAN PRAKTIKUM

Berikut adalah tujuan pelaksanaan praktikum pada bab ini:

1. Mahasiswa mampu memahami konsep array 1 dimensi serta cara mendeklarasikan, menginisialisasi, dan mengakses elemennya dalam Java
2. Mahasiswa mampu membuat program yang memanfaatkan array 1 dimensi untuk menyimpan dan mengolah data, termasuk menggunakan perulangan for dan foreach
3. Mahasiswa mampu menerapkan operasi aritmatika pada elemen array (total, rata-rata, nilai tertinggi, nilai terendah)
4. Mahasiswa mampu menerapkan algoritma pencarian (searching) dan pengurutan (sorting) sederhana pada array 1 dimensi
5. Mahasiswa mampu menerapkan array 1 dimensi untuk menyelesaikan studi kasus yang relevan dengan kehidupan kampus dan sehari-hari

---

## 2: HASIL PERCOBAAN & ANALISIS

### 2.1 Percobaan 1: Deklarasi, Inisialisasi, Mengisi, dan Menampilkan Elemen Array

Membuat array `bil` berkapasitas 4 elemen (5, 13, -7, 17) lalu menampilkannya dengan for, foreach, dan `Arrays.toString()`. File: `ArrayBilangan<NoAbsen>.java`.

#### 2.1.1 Kode Program Java
```java
// tulis kode ArrayBilangan<NoAbsen>.java di sini
```

#### 2.1.2 Hasil Running / Screenshot Output

![alt text](SS_P1.png)

#### 2.1.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Jika isi masing-masing elemen array `bil` diubah dengan angka 5.0, 12867, 7.5, 2000000, apa yang terjadi? Mengapa bisa demikian?
  * **Jawab:**
* **Pertanyaan 2:** Modifikasi kode program dengan melakukan inisialisasi elemen array sekaligus pada saat deklarasi (tanpa `new int[4]` dan pengisian satu per satu).
  * **Kode modifikasi:**
    ```java
    // tulis kode di sini
    ```
  * **Screenshot:**

    ![alt text](SS_P1_Q2.png)
* **Pertanyaan 3:** Ubah statement penampilan menjadi `System.out.println("bil[" + i + "] = " + bil[i] + ", double = " + (bil[i] * 2));`. Apa keluaran program? Jelaskan maksud statement tersebut.
  * **Jawab:**

    ![alt text](SS_P1_Q3.png)
* **Pertanyaan 4:** Jika kondisi for-loop diubah menjadi `i <= 4`, apa keluaran program? Mengapa demikian?
  * **Jawab:**

    ![alt text](SS_P1_Q4.png)
* **Pertanyaan 5:** Apa perbedaan antara menampilkan array menggunakan for loop, foreach loop, dan `Arrays.toString()`? Kapan sebaiknya masing-masing digunakan?
  * **Jawab:**

---

### 2.2 Percobaan 2: Studi Kasus SIAKAD - Input Nilai Mahasiswa dan Status Kelulusan

Dosen menginput nilai akhir 10 mahasiswa pada SIAKAD dan mengetahui status kelulusan (LULUS jika nilai > 70). File: `ArrayNilai<NoAbsen>.java`.

#### 2.2.1 Kode Program Java
```java
// tulis kode ArrayNilai<NoAbsen>.java di sini
```

#### 2.2.2 Hasil Running / Screenshot Output
Data uji: 85, 60, 72, 90, 45, 78, 66, 95, 50, 71 (boleh data lain).

![alt text](SS_P2.png)

#### 2.2.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Apa yang dimaksud dengan kondisi `i < nilaiAkhir.length` pada perulangan di atas?
  * **Jawab:**
* **Pertanyaan 2:** Modifikasi program agar hanya menampilkan nilai mahasiswa yang lulus saja (nilai > 70). Jelaskan alur programnya!
  * **Kode modifikasi:**
    ```java
    // tulis kode di sini
    ```
  * **Screenshot:**

    ![alt text](SS_P2_Q2.png)
  * **Alur program:**
* **Pertanyaan 3:** Ubah perulangan pada langkah 4 dan 5 dari for loop menjadi foreach loop. Apakah seluruh bagian program dapat diubah menjadi foreach? Jelaskan bagian mana yang bisa dan tidak bisa, beserta alasannya.
  * **Jawab:**
* **Pertanyaan 4:** Modifikasi program agar turut menghitung dan menampilkan jumlah mahasiswa yang lulus dan tidak lulus di akhir program.
  * **Kode modifikasi:**
    ```java
    // tulis kode di sini
    ```
  * **Screenshot:**

    ![alt text](SS_P2_Q4.png)

---

### 2.3 Percobaan 3: Operasi Aritmatika pada Array - Total, Rata-rata, Nilai Tertinggi dan Terendah

Melanjutkan studi kasus SIAKAD untuk menghasilkan ringkasan nilai (total, rata-rata, tertinggi, terendah, predikat kelas: >= 85 SANGAT BAIK, >= 70 BAIK, selebihnya PERLU PENDAMPINGAN). File: `ArrayRataNilai<NoAbsen>.java`.

#### 2.3.1 Kode Program Java
```java
// tulis kode ArrayRataNilai<NoAbsen>.java di sini
```

#### 2.3.2 Hasil Running / Screenshot Output

![alt text](SS_P3.png)

#### 2.3.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Modifikasi kode agar menampilkan banyaknya mahasiswa yang lulus (nilai > 70).
  * **Kode modifikasi:**
    ```java
    // tulis kode di sini
    ```
    ![alt text](SS_P3_Q1.png)
* **Pertanyaan 2:** Modifikasi program sehingga jumlah elemen array berdasarkan input pengguna (tidak selalu 10), lalu tetap dapat menghitung total, rata-rata, nilai tertinggi, dan nilai terendah dengan benar.
  * **Kode modifikasi:**
    ```java
    // tulis kode di sini
    ```
    ![alt text](SS_P3_Q2.png)
* **Pertanyaan 3:** Mengapa pada perhitungan rata-rata digunakan `(double) total / nilaiMhs.length`, bukan langsung `total / nilaiMhs.length`? Jelaskan!
  * **Jawab:**

---

### 2.4 Percobaan 4: Pencarian (Searching) dan Pengurutan (Sorting) Sederhana

#### 2.4.1 Kode Program Java

**Bagian A - Linear Search (`SearchNilai<NoAbsen>.java`):**
```java
// tulis kode di sini
```

**Bagian B - Bubble Sort (`SortNilai<NoAbsen>.java`):**
```java
// tulis kode di sini
```

#### 2.4.2 Hasil Running / Screenshot Output

**Bagian A (key ditemukan, mis. 90):**

![alt text](SS_P4A_ada.png)

**Bagian A (key tidak ditemukan, mis. 100):**

![alt text](SS_P4A_tidakada.png)

**Bagian B (hasil sorting):**

![alt text](SS_P4B.png)

#### 2.4.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Jelaskan maksud dari statement `break;` pada kode program Bagian A!
  * **Jawab:**
* **Pertanyaan 2:** Modifikasi Bagian A agar menerima input banyaknya elemen array, isi array, dan sebuah nilai (key) yang dicari dari pengguna, lalu mencetak indeks posisi key tersebut.
  * **Kode modifikasi:**
    ```java
    // tulis kode di sini
    ```
    ![alt text](SS_P4_Q2.png)
* **Pertanyaan 3:** Modifikasi Bagian A agar menampilkan pesan "Nilai yang dicari tidak ditemukan" dengan format pesan yang lebih informatif jika key tidak ada.
  * **Kode modifikasi:**
    ```java
    // tulis kode di sini
    ```
    ![alt text](SS_P4_Q3.png)
* **Pertanyaan 4:** Jelaskan langkah demi langkah cara kerja bubble sort pada Bagian B menggunakan data uji `{78, 65, 90, 55, 88, 72}`!
  * **Jawab:**

    | Iterasi i | Kondisi array setelah iterasi |
    | :---: | :--- |
    | 0 | |
    | 1 | |
    | 2 | |
    | 3 | |
    | 4 | |
* **Pertanyaan 5:** Modifikasi program Bagian B agar mengurutkan array dari terbesar ke terkecil (descending).
  * **Kode modifikasi:**
    ```java
    // tulis kode di sini
    ```
    ![alt text](SS_P4_Q5.png)

---

## 3: TUGAS MANDIRI

- [ ] **Tugas 1: Pengelolaan Nilai Mahasiswa** - Program menyimpan dan mengelola nilai mahasiswa (bilangan bulat): input banyaknya nilai, input setiap nilai, hitung rata-rata, tampilkan nilai tertinggi dan terendah, serta tampilkan semua nilai beserta status kelulusan (LULUS / TIDAK LULUS).

- [ ] **Tugas 2: Aplikasi Pemesanan Kafe Kampus** - Program mengelola pemesanan dengan data menu:
  ```java
  String[] menu = {"Nasi Goreng", "Mie Goreng", "Roti Bakar", "Kentang Goreng", "Teh Tarik", "Cappucino", "Chocolate Ice"};
  int[] harga = {15000, 13000, 10000, 12000, 8000, 18000, 20000};
  ```
  Ketentuan: (a) fitur pencarian menu dengan linear search (tampilkan harga, atau "tidak tersedia"); (b) fitur pemesanan: input jumlah item, pilih nama menu tervalidasi, simpan nama pesanan di array 1 dimensi terpisah; (c) hitung total biaya; (d) tampilkan daftar pesanan dan total biaya dengan format rapi.

### 3.1 Implementasi Kode Tugas

**Tugas 1:**
```java
// tulis kode Tugas 1 di sini
```
![alt text](SS_Tugas1.png)

**Tugas 2:**
```java
// tulis kode Tugas 2 di sini
```
![alt text](SS_Tugas2.png)

---

## 4: KESIMPULAN

(Tulis kesimpulan Anda tentang array 1 dimensi di sini.)

# JOBSHEET 14 - FUNGSI REKURSIF

**Identitas Mahasiswa:**
* **Nama:** Fahri Raihan Baldan
* **NIM:** 264107020067
* **Kelas / No. Presensi:** 1D/15

---

## 1: TUJUAN PRAKTIKUM

Berikut adalah tujuan pelaksanaan praktikum pada bab ini:

1. Mahasiswa memahami konsep fungsi rekursif
2. Mahasiswa mampu mengimplementasikan fungsi rekursif dalam kode program

---

## 2: HASIL PERCOBAAN & ANALISIS

### 2.1 Percobaan 1: Fungsi Faktorial secara Rekursif dan Iteratif

Menghitung faktorial dengan `faktorialRekursif()` dan `faktorialIteratif()` sebagai pembanding. Project `Rekursif`, file `Percobaan1`.

#### 2.1.1 Kode Program Java
```java
// tulis kode Percobaan1 di sini
```

#### 2.1.2 Hasil Running / Screenshot Output

![alt text](SS_P1.png)

#### 2.1.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Apa yang dimaksud fungsi rekursif? Tunjukkan Base Case dan Recursion Call pada `faktorialRekursif()` serta kegunaan masing-masing.
  * **Jawab:**
* **Pertanyaan 2:** Jalankan dengan n = 0, 1, dan 5. Bandingkan hasil `faktorialRekursif()` dan `faktorialIteratif()`. Jelaskan perbedaan alur eksekusinya.

  | n | Rekursif | Iteratif |
  | :---: | :---: | :---: |
  | 0 | | |
  | 1 | | |
  | 5 | | |

  * **Screenshot:**

    ![alt text](SS_P1_Q2.png)
  * **Jawab:**
* **Pertanyaan 3:** Tanpa menjalankan program, jabarkan trace fase ekspansi dan fase substitusi dari `faktorialRekursif(4)`, lalu jalankan untuk memeriksa.
  * **Trace ekspansi:**
  * **Trace substitusi:**
  * **Screenshot:**

    ![alt text](SS_P1_Q3.png)
* **Pertanyaan 4:** Ubah Recursion Call menjadi `faktorialRekursif(n+1)` dan jalankan dengan n = 5. Jelaskan mengapa terjadi `StackOverflowError` dan perbaiki kodenya.
  * **Screenshot error:**

    ![alt text](SS_P1_Q4.png)
  * **Jawab:**
  * **Kode perbaikan:**
    ```java
    // tulis kode di sini
    ```

---

### 2.2 Percobaan 2: Fungsi Perpangkatan secara Rekursif

Fungsi `hitungPangkat(int x, int y)` secara rekursif dengan input dari Scanner. File: `Percobaan2`.

#### 2.2.1 Kode Program Java
```java
// tulis kode Percobaan2 di sini
```

#### 2.2.2 Hasil Running / Screenshot Output

![alt text](SS_P2.png)

#### 2.2.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Kapan pemanggilan `hitungPangkat()` berhenti? Tunjukkan Base Case dan Recursion Call.
  * **Jawab:**
* **Pertanyaan 2:** Prediksi hasil `hitungPangkat(5,0)` dan `hitungPangkat(0,5)`, lalu jalankan. Jelaskan hasilnya.
  * **Prediksi:**
  * **Screenshot:**

    ![alt text](SS_P2_Q2.png)
  * **Jawab:**
* **Pertanyaan 3:** Tambahkan kode untuk mencetak deret perhitungan pangkat, mis. `hitungPangkat(2,5)` dicetak `2x2x2x2x2x1 = 32`.
  * **Kode:**
    ```java
    // tulis kode di sini
    ```
    ![alt text](SS_P2_Q3.png)
* **Pertanyaan 4:** Buat `hitungPangkatIteratif()` sebagai pembanding. Uji kedua fungsi dengan input yang sama dan bandingkan.
  * **Kode:**
    ```java
    // tulis kode di sini
    ```
    ![alt text](SS_P2_Q4.png)
  * **Perbandingan:**

---

### 2.3 Percobaan 3: Perhitungan Saldo Investasi secara Rekursif

Fungsi `hitungLaba(double saldo, int tahun)` dengan laba 11% per tahun (1.11 x saldo per tahun). File: `Percobaan3`.

#### 2.3.1 Kode Program Java
```java
// tulis kode Percobaan3 di sini
```

#### 2.3.2 Hasil Running / Screenshot Output

![alt text](SS_P3.png)

#### 2.3.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Tunjukkan Base Case dan Recursion Call pada `hitungLaba()` serta kegunaannya.
  * **Jawab:**
* **Pertanyaan 2:** Jabarkan trace fase ekspansi dan substitusi dari `hitungLaba(100000,3)`, lalu jalankan.
  * **Trace ekspansi:**
  * **Trace substitusi:**
  * **Screenshot:**

    ![alt text](SS_P3_Q2.png)
* **Pertanyaan 3:** Prediksi hasil `hitungLaba(100000,0)` dan `hitungLaba(100000,1)`, lalu buktikan.
  * **Prediksi:**
  * **Screenshot:**

    ![alt text](SS_P3_Q3.png)
* **Pertanyaan 4:** Modifikasi `hitungLaba()` agar persentase laba menjadi parameter tambahan. Uji dengan saldo Rp100.000, laba 5% dan 10%, 3 tahun. Bandingkan hasilnya.
  * **Kode modifikasi:**
    ```java
    // tulis kode di sini
    ```
  * **Screenshot:**

    ![alt text](SS_P3_Q4.png)

    | Persentase laba | Saldo setelah 3 tahun |
    | :---: | :--- |
    | 5% | |
    | 10% | |

---

## 3: TUGAS MANDIRI

- [ ] **Tugas 1: Penjumlahan N Bilangan** - Program dengan fungsi rekursif dan iteratif untuk menghitung dan mencetak total N bilangan. Nomor absen **ganjil**: N bilangan ganjil pertama (1 + 3 + 5 + ...). Nomor absen **genap**: N bilangan genap pertama (2 + 4 + 6 + ...). Bandingkan hasil kedua fungsi.

  Contoh N = 5 (ganjil): `1 + 3 + 5 + 7 + 9 = 25`; (genap): `2 + 4 + 6 + 8 + 10 = 30`.

- [ ] **Tugas 2: Diskon Bertingkat** - Toko memberi diskon bertingkat 10% pada setiap tahap dari harga setelah diskon sebelumnya. Fungsi rekursif menghitung harga akhir dari input harga awal dan jumlah tahapan diskon; tampilkan harga tiap tahap dan harga akhir.

  Contoh (100000, 3 tahap): Rp90000,00 → Rp81000,00 → Rp72900,00; harga akhir Rp72900,00.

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

(Tulis kesimpulan Anda tentang fungsi rekursif di sini.)

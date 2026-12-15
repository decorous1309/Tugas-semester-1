# JOBSHEET 12 - FUNGSI 1

**Identitas Mahasiswa:**
* **Nama:** Fahri Raihan Baldan
* **NIM:** 264107020067
* **Kelas / No. Presensi:** 1D/15

---

## 1: TUJUAN PRAKTIKUM

Berikut adalah tujuan pelaksanaan praktikum pada bab ini:

1. Mahasiswa mampu memahami penggunaan fungsi static pada Java dengan parameter dan mengembalikan nilai
2. Mahasiswa mampu membuat program menggunakan fungsi static dan mengeksekusi fungsi tersebut
3. Mahasiswa mampu menggunakan parameter varargs dan membandingkan program yang ditulis dengan fungsi dan tanpa fungsi

---

## 2: HASIL PERCOBAAN & ANALISIS

### 2.1 Percobaan 1: Membuat Fungsi Tanpa Parameter

Membuat fungsi `Menu()` (daftar menu resto kafe) dan memanggilnya dari `main`. Package `Jobsheet12`, file `KafeNoAbsen.java`.

#### 2.1.1 Kode Program Java
```java
// tulis kode KafeNoAbsen.java di sini
```

#### 2.1.2 Hasil Running / Screenshot Output

![alt text](SS_P1.png)

#### 2.1.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Apakah fungsi tanpa parameter selalu harus bertipe `void`? Jelaskan, lalu berikan satu contoh fungsi tanpa parameter yang mengembalikan nilai (mis. `jumlahMenu()` yang mengembalikan 6).
  * **Jawab:**
  * **Kode contoh:**
    ```java
    // tulis kode di sini
    ```
* **Pertanyaan 2:** Panggil `Menu()` tiga kali di `main`. Bandingkan dengan menulis langsung perintahnya di `main` tanpa fungsi: berapa baris kode pada masing-masing cara? Apa keuntungan fungsi?
  * **Screenshot:**

    ![alt text](SS_P1_Q2.png)
  * **Jawab:**
* **Pertanyaan 3:** Hapus kata kunci `static` pada `Menu()`, lalu kompilasi. Pesan error apa yang muncul? Jelaskan penyebabnya.
  * **Screenshot error:**

    ![alt text](SS_P1_Q3.png)
  * **Jawab:**
* **Pertanyaan 4:** Pindahkan deklarasi `Menu()` ke bawah `main`. Apakah hasilnya berubah? Uraikan alur eksekusi dan jelaskan mengapa urutan penulisan fungsi tidak memengaruhi urutan eksekusi.
  * **Jawab:**

---

### 2.2 Percobaan 2: Membuat Fungsi dengan Parameter

Fungsi `Menu(String namaPelanggan, boolean isMember)` dipanggil dengan `Menu("Andi", true)` dan `Menu("Budi", false)`.

#### 2.2.1 Kode Program Java
```java
// tulis kode di sini
```

#### 2.2.2 Hasil Running / Screenshot Output

**Menu("Andi", true):**

![alt text](SS_P2_andi.png)

**Menu("Budi", false):**

![alt text](SS_P2_budi.png)

#### 2.2.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Apa kegunaan parameter dalam fungsi? Jelaskan dengan mengacu pada `namaPelanggan` dan `isMember`; bandingkan hasil `Menu("Andi", true)` dan `Menu("Budi", false)`.
  * **Jawab:**
* **Pertanyaan 2:** Jelaskan perbedaan parameter dan argumen dengan menunjuk deklarasi `Menu(String namaPelanggan, boolean isMember)` dan pemanggilan `Menu("Andi", true)`.
  * **Jawab:**
* **Pertanyaan 3:** Coba `Menu()` dan `Menu(true, "Andi")`. Tuliskan pesan error masing-masing. Aturan apa yang harus dipenuhi argumen saat memanggil fungsi?
  * **Screenshot error:**

    ![alt text](SS_P2_Q3a.png)
    ![alt text](SS_P2_Q3b.png)
  * **Jawab:**
* **Pertanyaan 4:** Modifikasi: (a) tambah parameter `jamKunjung` (int), jam 14-16 tampilkan "Happy Hour! Diskon 20% untuk semua minuman"; (b) `main` membaca nama, status member (y/n), jam kunjung dari Scanner; (c) uji pelanggan "Budi" member pukul 15.
  * **Kode modifikasi:**
    ```java
    // tulis kode di sini
    ```
  * **Screenshot:**

    ![alt text](SS_P2_Q4.png)
* **Pertanyaan 5:** Tuliskan output potongan kode `ubahNama()`, lalu jelaskan mengapa perubahan `nama` di dalam fungsi tidak memengaruhi `nama` di `main`. Apakah parameter sama dengan variabel di `main`?
  * **Prediksi output:**
  * **Screenshot:**

    ![alt text](SS_P2_Q5.png)
  * **Jawab:**

---

### 2.3 Percobaan 3: Membuat Fungsi dengan Nilai Kembalian

Fungsi `hitungTotalHarga<NoAbsen>(int pilihanMenu, int banyakItem)` dengan array harga, dipanggil dari `main` dan hasilnya disimpan ke `totalBayar`.

#### 2.3.1 Kode Program Java
```java
// tulis kode di sini
```

#### 2.3.2 Hasil Running / Screenshot Output

![alt text](SS_P3.png)

#### 2.3.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Sebutkan tipe data nilai kembalian dan parameter `hitungTotalHarga<NoAbsen>` serta artinya. Bandingkan dengan `Menu()` bertipe `void`. Kapan fungsi membutuhkan nilai kembalian?
  * **Jawab:**
* **Pertanyaan 2:** (a) Panggil fungsi tanpa menyimpan nilai kembaliannya; (b) hapus baris `return hargaTotal;` lalu kompilasi. Mana yang error? Simpulkan aturan `return`.
  * **Screenshot:**

    ![alt text](SS_P3_Q2a.png)
    ![alt text](SS_P3_Q2b.png)
  * **Jawab:**
* **Pertanyaan 3:** Masukkan nomor menu 7, lalu 0. Error apa dan penyebabnya? Lalu modifikasi: (a) pesan lebih dari satu jenis menu dengan total keseluruhan; (b) menu di luar 1-6 ditolak dengan "Menu tidak tersedia".
  * **Screenshot error:**

    ![alt text](SS_P3_Q3_error.png)
  * **Penyebab:**
  * **Kode modifikasi:**
    ```java
    // tulis kode di sini
    ```
  * **Screenshot:**

    ![alt text](SS_P3_Q3.png)
* **Pertanyaan 4:** Buat `hitungDiskon(int total, String kodePromo, boolean isMember)` yang mengembalikan nominal diskon (DISKON50 = 50%, DISKON30 = 30%, selain itu "Kode promo invalid"; member +10%). `main` menampilkan total harga, diskon, dan total bayar.
  * **Kode:**
    ```java
    // tulis kode di sini
    ```
  * **Screenshot:**

    ![alt text](SS_P3_Q4.png)

---

### 2.4 Percobaan 4: Fungsi Varargs

Fungsi `daftarPengunjung(String... namaPengunjung)`. File: `PengunjungCafe<NoAbsen>.java`.

#### 2.4.1 Kode Program Java
```java
// tulis kode PengunjungCafe<NoAbsen>.java di sini
```

#### 2.4.2 Hasil Running / Screenshot Output

![alt text](SS_P4.png)

#### 2.4.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Jelaskan arti `String... namaPengunjung`. Berapa argumen yang boleh dikirim? Buktikan dengan `daftarPengunjung()` tanpa argumen: error kompilasi, error runtime, atau tetap berjalan? Bagaimana outputnya?
  * **Screenshot:**

    ![alt text](SS_P4_Q1.png)
  * **Jawab:**
* **Pertanyaan 2:** Buktikan `namaPengunjung` diperlakukan sebagai array: (a) modifikasi dengan for-each; (b) jalankan `String[] tamu = {"Ali","Budi","Citra"}; daftarPengunjung(tamu);`. Simpulkan hubungan varargs dan array.
  * **Kode:**
    ```java
    // tulis kode di sini
    ```
    ![alt text](SS_P4_Q2.png)
  * **Jawab:**
* **Pertanyaan 3:** Ubah menjadi `daftarPengunjung(int nomorMeja, String... namaPengunjung)`, lalu coba (a) `(String... namaPengunjung, int nomorMeja)` dan (b) `(String... namaPengunjung, int... nomorMeja)`. Sebutkan dua aturan penulisan varargs.
  * **Screenshot error:**

    ![alt text](SS_P4_Q3a.png)
    ![alt text](SS_P4_Q3b.png)
  * **Jawab:**
* **Pertanyaan 4:** Buat `hitungTotalBelanja(int... harga)` yang mengembalikan jumlah seluruh harga. Uji dengan 1, 3, dan 5 argumen.
  * **Kode:**
    ```java
    // tulis kode di sini
    ```
    ![alt text](SS_P4_Q4.png)

---

### 2.5 Percobaan 5: Program dengan Fungsi versus Tanpa Fungsi

Menghitung luas persegi panjang dan volume balok, versi tanpa fungsi dan dengan fungsi (`hitungLuas`, `hitungVolume`). File: `HitungBalok<NoAbsen>.java`.

#### 2.5.1 Kode Program Java

**Versi tanpa fungsi:**
```java
// tulis kode di sini
```

**Versi dengan fungsi:**
```java
// tulis kode di sini
```

#### 2.5.2 Hasil Running / Screenshot Output

**Tanpa fungsi:**

![alt text](SS_P5_tanpa.png)

**Dengan fungsi:**

![alt text](SS_P5_dengan.png)

#### 2.5.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Jalankan kedua versi dengan panjang = 4, lebar = 3, tinggi = 5. Apakah output sama? Uraikan urutan eksekusi versi dengan fungsi, termasuk saat `hitungLuas` dipanggil dari `hitungVolume`.
  * **Jawab:**
* **Pertanyaan 2:** Tuliskan output program `LacakFungsi` tanpa menjalankannya, lalu jalankan. Jelaskan urutan pemanggilan fungsi pada baris 18 sampai 21.
  * **Prediksi output:**
  * **Screenshot:**

    ![alt text](SS_P5_Q2.png)
  * **Jawab:**
* **Pertanyaan 3:** Jika `hitungVolume(t, p, l)` diubah menjadi `hitungVolume(p, l, t)`, apakah hasilnya berbeda? Mengapa? Berikan satu contoh fungsi lain yang salah jika urutan argumen tertukar. Dapatkah compiler mendeteksinya? Bandingkan dengan `Menu(true, "Andi")`.
  * **Jawab:**
* **Pertanyaan 4:** Tambahkan `hitungLuasPermukaanBalok(int p, int l, int t)` yang memanfaatkan `hitungLuas`, lalu hitung luas permukaan dan volume 3 balok berukuran berbeda. Bandingkan dengan versi tanpa fungsi.
  * **Kode:**
    ```java
    // tulis kode di sini
    ```
  * **Screenshot:**

    ![alt text](SS_P5_Q4.png)
  * **Perbandingan:**

---

## 3: TUGAS MANDIRI

- [ ] **Tugas 1: Bangun Ruang** - Nomor absen **ganjil**: class `TabungKerucut<NoAbsen>` dengan `luasLingkaran(double r)`, `volumeTabung(double r, double t)` (memanggil luasLingkaran), `luasPermukaanTabung(double r, double t)`, `volumeKerucut(double r, double t)` (memanggil volumeTabung, dibagi 3). Nomor absen **genap**: class `KubusLimas<NoAbsen>` dengan `luasPersegi(int s)`, `volumeKubus(int s)`, `luasPermukaanKubus(int s)` (memanggil luasPersegi), `volumeLimasPersegi(int s, int t)` (double, memanggil luasPersegi, hasil tidak terpotong). `main` menampilkan menu berulang sampai pengguna memilih 0.

- [ ] **Tugas 2: Bank Sampah** - Class `BankSampah<NoAbsen>` dengan fungsi `inputSetoran(n)` (return `double[]`), `tampilSetoran(array)`, `totalSetoran(array)` (return double), `hitungSaldo(berat, hargaPerKg)` (Rp3.000/kg, return double, tampilkan saldo tiap nasabah), `nasabahTerbanyak(array)` (return indeks int), dan `main` yang membaca N lalu memanggil semua fungsi.

- [ ] **Tugas 3: Rekap Laundry** - Class `RekapLaundry<NoAbsen>` dengan array 2 dimensi (4 layanan x 6 hari) dan array 1 dimensi nama layanan serta harga/kg.

  | Layanan | Harga/kg | Senin | Selasa | Rabu | Kamis | Jumat | Sabtu |
  | :--- | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
  | Cuci Kering | Rp6.000 | 12 | 15 | 10 | 18 | 20 | 25 |
  | Cuci Setrika | Rp8.000 | 20 | 18 | 22 | 15 | 30 | 35 |
  | Setrika Saja | Rp5.000 | 8 | 5 | 10 | 7 | 6 | 12 |
  | Express | Rp12.000 | 3 | 6 | 2 | 5 | 8 | 10 |

  (a) Fungsi: input data, tampil tabel, `totalPerLayanan(int[][] data, int idxLayanan)`, layanan dengan total tertinggi, `hariTersibuk(int[][] data)`, pendapatan tiap layanan dan total. (b) Modifikasi agar jumlah layanan, jumlah hari, nama layanan, dan harga/kg dibaca dari input (hari ditampilkan Hari ke-1, Hari ke-2, dst).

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

**Tugas 3 (a):**
```java
// tulis kode Tugas 3a di sini
```
![alt text](SS_Tugas3a.png)

**Tugas 3 (b):**
```java
// tulis kode Tugas 3b di sini
```
![alt text](SS_Tugas3b.png)

---

## 4: KESIMPULAN

(Tulis kesimpulan Anda tentang fungsi static, parameter, nilai kembalian, dan varargs di sini.)

# JOBSHEET LATIHAN - ARRAY 1 DIMENSI, ARRAY 2 DIMENSI, DAN FUNCTION (PERTEMUAN 15)

**Identitas Mahasiswa:**
* **Nama:** Fahri Raihan Baldan
* **NIM:** 264107020067
* **Kelas / No. Presensi:** 1D/15

---

## 1: TUJUAN PRAKTIKUM

Berikut adalah tujuan pelaksanaan praktikum pada bab ini:

1. Mahasiswa mampu mereview konsep array 1 dimensi, array 2 dimensi, dan function dalam Java
2. Mahasiswa mampu memilih struktur array yang tepat (1 dimensi atau 2 dimensi) sesuai kebutuhan studi kasus
3. Mahasiswa mampu memisahkan logika program ke dalam function yang dipanggil dari `main`

---

## 2: TUGAS

### 2.1 Tugas 1: Evaluasi Kecepatan Internet Satu Pelanggan

Penyedia layanan internet menguji kecepatan koneksi satu pelanggan sebanyak 5 kali (Mbps; 0 = uji gagal). Simpan di array berukuran 5, hitung jumlah uji gagal, hitung rata-rata uji berhasil saja (jika semua gagal, rata-rata 0), lalu tampilkan status LAYAK jika rata-rata >= 20, selain itu TIDAK LAYAK. Function `hitungRataRata(double[] hasilUji, int jumlahGagal)` dan `tentukanStatus(double rata)` dipanggil dari `main`. File: `Internet<NoAbsen>.java`.

Contoh: 25, 0, 30, 20, 0 → gagal 2, rata-rata 25.0, LAYAK.

#### 2.1.1 Kode Program Java
```java
// tulis kode Internet<NoAbsen>.java di sini
```

#### 2.1.2 Hasil Running / Screenshot Output

| Uji | Data (5 hasil uji) | Gagal | Rata-rata | Status |
| :---: | :--- | :---: | :---: | :---: |
| 1 | 25, 0, 30, 20, 0 | 2 | 25.0 | LAYAK |
| 2 | | | | |
| 3 | 0, 0, 0, 0, 0 | 5 | 0 | TIDAK LAYAK |

![alt text](SS_Tugas1_uji1.png)
![alt text](SS_Tugas1_uji2.png)
![alt text](SS_Tugas1_uji3.png)

---

### 2.2 Tugas 2: Rekap Jam Kerja Beberapa Pegawai

Rekap jam kerja beberapa pegawai selama 5 hari. Input jumlah pegawai, lalu nama dan jam kerja hari 1-5, simpan dalam array 2 dimensi `[jumlah pegawai][5]`. Jam kerja harus 0-12, jika tidak valid tampilkan "Jam tidak valid, ulangi!" dan minta ulang hari yang sama. Untuk tiap pegawai tampilkan jam terbanyak dalam sehari dan status LEMBUR (total > 40) atau TIDAK LEMBUR. Setelah semua diproses, tampilkan total jam seluruh pegawai tiap hari dan hari dengan total tertinggi. Function `cariJamTerbanyak(...)` dan `tentukanStatusLembur(...)` dipanggil dari `main`. File: `Pegawai_<NoAbsen>.java`.

Contoh: Sari (8,9,10,8,9) total 44, terbanyak 10, LEMBUR; Joko (7,8,8,6,8) total 37, terbanyak 8, TIDAK LEMBUR; total per hari 15, 17, 18, 14, 17; hari tertinggi hari 3.

#### 2.2.1 Kode Program Java
```java
// tulis kode Pegawai_<NoAbsen>.java di sini
```

#### 2.2.2 Hasil Running / Screenshot Output

| Uji | Keterangan | Hasil sesuai? |
| :---: | :--- | :---: |
| 1 | Data contoh (Sari, Joko) | |
| 2 | Input jam tidak valid (mis. 13) | |
| 3 | Variasi lain | |

![alt text](SS_Tugas2_uji1.png)
![alt text](SS_Tugas2_uji2.png)
![alt text](SS_Tugas2_uji3.png)

---

### 2.3 Tugas 3: Rekap Nilai Mahasiswa Menggunakan Function

Rekap nilai akhir mahasiswa satu kelas; setelah tiap mahasiswa tanya "Tambah mahasiswa? (y/t):". Input nama, nilai Kuis, UTS, UAS, dan 5 nilai Tugas (0-100, validasi ulang). Nilai Akhir (NA) = 35% Kuis + 15% UTS + 30% UAS + 20% rata-rata Tugas; LULUS jika NA > 50, selain itu TIDAK LULUS. Function `hitungNilaiAkhir(...)` dan `tentukanStatus(...)` dipanggil dari `main`. Di akhir, tampilkan jumlah mahasiswa, jumlah lulus, dan jumlah tidak lulus. File: `NilaiMhs<NoAbsen>.java`.

#### 2.3.1 Kode Program Java
```java
// tulis kode NilaiMhs<NoAbsen>.java di sini
```

#### 2.3.2 Hasil Running / Screenshot Output

| Uji | Keterangan | Hasil sesuai? |
| :---: | :--- | :---: |
| 1 | 2-3 mahasiswa (lulus dan tidak lulus) | |
| 2 | Input nilai tidak valid (mis. 105) | |

![alt text](SS_Tugas3_uji1.png)
![alt text](SS_Tugas3_uji2.png)

---

## 3: KESIMPULAN

(Tulis kesimpulan Anda tentang pemilihan array 1 dimensi/2 dimensi dan penggunaan function di sini.)

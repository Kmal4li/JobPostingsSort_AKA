# LinkedIn Job Sorter: Pengurutan Lowongan Kerja Berdasarkan Views Menggunakan Merge Sort

Aplikasi berbasis Java untuk mengurutkan data lowongan pekerjaan dari dataset LinkedIn berdasarkan jumlah views secara descending (tertinggi ke terendah). Proyek ini mengimplementasikan dan membandingkan dua algoritma sorting, yaitu Shell Sort dan Merge Sort, dengan Merge Sort sebagai algoritma utama berdasarkan hasil analisis kompleksitas dan pengujian performa.

---

## 1. Identitas Anggota

| NIM | Nama Lengkap |
|---|---|
| 103022500037 | Muhammad Akmal Ali |
| 103022530002 | Glenn Akhtar Fawwazzz |

**Mata Kuliah:** Analisis Kompleksitas Algoritma  
**Kelas:** SE-49-01  
**Program Studi:** S1 Rekayasa Perangkat Lunak  
**Fakultas:** Informatika  
**Universitas:** Telkom University  
**Tahun Akademik:** 2026/2027

---

## 2. Deskripsi Studi Kasus

### Latar Belakang

LinkedIn merupakan platform profesional yang menyediakan berbagai informasi lowongan pekerjaan. Data lowongan pekerjaan memiliki beberapa atribut, seperti judul pekerjaan (title), nama perusahaan (company_name), lokasi (location), dan jumlah tampilan (views).

Permasalahan yang diangkat dalam proyek ini adalah bagaimana mengurutkan data lowongan pekerjaan berdasarkan jumlah views agar pengguna dapat mengetahui lowongan yang memiliki tingkat perhatian paling tinggi.

Apabila jumlah data semakin banyak, proses pengurutan perlu menggunakan algoritma yang efisien agar waktu pemrosesan tetap terkendali.

Oleh karena itu, proyek ini mengimplementasikan dua algoritma, yaitu Shell Sort dan Merge Sort, kemudian membandingkan performanya berdasarkan waktu eksekusi dan jumlah perbandingan elemen.

### Tujuan

1. Mengimplementasikan Shell Sort dan Merge Sort dalam aplikasi berbasis Java.
2. Mengurutkan lowongan pekerjaan berdasarkan jumlah views secara descending.
3. Membandingkan performa kedua algoritma berdasarkan waktu eksekusi dan jumlah perbandingan.
4. Menganalisis kompleksitas waktu dan ruang masing-masing algoritma.
5. Menentukan algoritma yang lebih sesuai untuk menangani pertumbuhan jumlah data lowongan pekerjaan.

### Dataset

Dataset yang digunakan berasal dari Kaggle:

[LinkedIn Job Postings 2023–2024](https://www.kaggle.com/datasets/arshkon/linkedin-job-postings)

Dataset yang digunakan dalam proyek ini memiliki sekitar 40.000 baris data dengan atribut title yang terisi.

Atribut utama yang digunakan:

| Atribut | Deskripsi |
|---|---|
| title | Judul atau posisi pekerjaan |
| company_name | Nama perusahaan yang membuka lowongan |
| location | Lokasi pekerjaan |
| views | Jumlah tampilan lowongan pekerjaan |

Pengurutan dilakukan berdasarkan atribut `views` dari nilai terbesar ke terkecil.

---

## 3. Deskripsi Algoritma

### 3.1 Shell Sort

Shell Sort merupakan algoritma pengurutan yang dikembangkan dari Insertion Sort. Algoritma ini menggunakan konsep gap atau jarak untuk membandingkan dan memindahkan elemen.

Berbeda dengan Insertion Sort yang membandingkan elemen berdekatan, Shell Sort memungkinkan elemen berpindah dalam jarak yang lebih jauh menggunakan gap.

**Cara Kerja:**

1. Menentukan gap awal sebesar setengah dari jumlah data (n/2).
2. Membandingkan elemen yang memiliki jarak sesuai nilai gap.
3. Memindahkan elemen ke posisi yang sesuai berdasarkan urutan descending.
4. Mengurangi gap dengan membaginya menjadi dua.
5. Mengulangi proses hingga gap bernilai 1.
6. Setelah seluruh tahap selesai, data berada dalam urutan descending.

**Contoh:**

Data awal:

`[20, 50, 10, 40, 30, 60]`

Hasil pengurutan descending:

`[60, 50, 40, 30, 20, 10]`

**Alasan Pemilihan:**

Shell Sort dipilih sebagai algoritma pembanding karena memiliki mekanisme pengurutan yang relatif sederhana dan tidak membutuhkan array tambahan berukuran sebesar data yang diurutkan.

Algoritma ini relevan untuk menguji bagaimana penggunaan gap memengaruhi jumlah perbandingan dan waktu pengurutan pada berbagai kondisi data.

### 3.2 Merge Sort

Merge Sort merupakan algoritma pengurutan yang menggunakan pendekatan Divide and Conquer. Algoritma ini menyelesaikan permasalahan dengan membagi data menjadi bagian-bagian kecil, mengurutkannya, kemudian menggabungkannya kembali.

**Cara Kerja:**

1. Membagi array menjadi dua bagian.
2. Membagi kembali setiap bagian secara rekursif hingga tersisa satu elemen.
3. Mengurutkan setiap bagian kecil.
4. Menggabungkan dua bagian dengan membandingkan nilai elemennya.
5. Memasukkan elemen dengan nilai views lebih besar terlebih dahulu.
6. Mengulangi proses penggabungan hingga seluruh data tersusun descending.

**Contoh:**

Data awal:

`[20, 50, 10, 40, 30, 60]`

Hasil pengurutan descending:

`[60, 50, 40, 30, 20, 10]`

**Alasan Pemilihan:**

Merge Sort dipilih karena mempunyai kompleksitas waktu O(n log n) pada Best Case, Average Case, dan Worst Case.

Karakteristik tersebut membuat Merge Sort sesuai untuk mengurutkan data dalam jumlah besar karena pertumbuhan pekerjaan algoritmanya lebih konsisten dibandingkan algoritma yang memiliki kompleksitas Worst Case O(n²).

Merge Sort juga digunakan sebagai algoritma utama berdasarkan hasil pengujian dan analisis performa.

### 3.3 Perbandingan Karakteristik Algoritma

| Aspek | Shell Sort | Merge Sort |
|---|---|---|
| Pendekatan | Gap-based sorting | Divide and Conquer |
| Mekanisme | Membandingkan elemen berdasarkan gap | Membagi dan menggabungkan array |
| Penggunaan rekursi | Tidak | Ya |
| Array tambahan | Tidak memerlukan array tambahan sebesar input | Memerlukan array sementara |
| Ruang tambahan | O(1) | O(n) |
| Keunggulan | Hemat memori | Kompleksitas waktu konsisten |
| Kekurangan | Performa dipengaruhi gap dan susunan data | Membutuhkan memori tambahan |

---

## 4. Teknologi dan Struktur Proyek

### Teknologi yang Digunakan

- **Bahasa Pemrograman:** Java
- **Editor:** Visual Studio Code
- **Data Source:** Kaggle LinkedIn Job Postings
- **Format Dataset:** CSV
- **Version Control:** Git dan GitHub

### Struktur Direktori

```text
JobPostingsSort_AKA/
│
├── dataset/
│   └── postings.csv
│
├── src/
│   ├── app/
│   │   └── Main.java
│   │
│   ├── benchmark/
│   │   └── RunBenchmark.java
│   │
│   ├── model/
│   │   └── Job.java
│   │
│   ├── service/
│   │   └── CsvReader.java
│   │
│   └── strategy/
│       ├── SortingStrategy.java
│       ├── ShellSort.java
│       └── MergeSort.java
│
├── results/
│   └── benchmark-results.csv
│
└── README.md
```

**Penjelasan komponen:**

| File | Fungsi |
|---|---|
| Main.java | Menjalankan aplikasi dan menampilkan menu utama |
| Job.java | Menyimpan atribut data lowongan pekerjaan |
| CsvReader.java | Membaca dan memproses dataset CSV |
| SortingStrategy.java | Interface untuk pemilihan strategi sorting |
| ShellSort.java | Implementasi algoritma Shell Sort |
| MergeSort.java | Implementasi algoritma Merge Sort |
| RunBenchmark.java | Melakukan pengujian performa kedua algoritma |

---

## 5. Cara Menjalankan Aplikasi

### 5.1 Persyaratan

Sebelum menjalankan aplikasi, pastikan perangkat sudah memiliki:

1. Java Development Kit (JDK).
2. Visual Studio Code atau terminal.
3. Git untuk melakukan clone repository.
4. Dataset LinkedIn Job Postings dalam format CSV.

Periksa instalasi Java melalui terminal:

```bash
java -version
javac -version
```

Pastikan perintah tersebut dapat dijalankan dan compiler Java tersedia.

### 5.2 Clone Repository

Buka terminal, kemudian jalankan:

```bash
git clone -b akmal https://github.com/Kmal4li/JobPostingsSort_AKA.git
```

Masuk ke direktori proyek:

```bash
cd JobPostingsSort_AKA
```

### 5.3 Menyiapkan Dataset

Unduh dataset dari Kaggle:

https://www.kaggle.com/datasets/arshkon/linkedin-job-postings

Pastikan file CSV yang digunakan bernama:

```text
postings.csv
```

Letakkan file tersebut di dalam folder:

```text
dataset/postings.csv
```

Pastikan nama file dan struktur direktori sesuai dengan konfigurasi aplikasi.

### 5.4 Kompilasi Program

Jalankan perintah berikut dari direktori utama proyek:

```bash
javac -d out src\model\Job.java src\strategy\SortingStrategy.java src\strategy\ShellSort.java src\strategy\MergeSort.java src\service\CsvReader.java src\benchmark\RunBenchmark.java src\app\Main.java
```

Perintah tersebut akan mengompilasi seluruh file Java dan menyimpan hasil kompilasi ke dalam folder `out`.

### 5.5 Menjalankan Aplikasi

Setelah proses kompilasi berhasil, jalankan:

```bash
java -cp out app.Main
```

Aplikasi akan menampilkan menu utama melalui terminal.

### 5.6 Menjalankan Benchmark

Untuk melakukan pengujian performa kedua algoritma, pilih menu benchmark pada aplikasi.

Benchmark akan menguji beberapa ukuran data:

- 100 data
- 200 data
- 400 data
- 600 data
- 800 data
- 1.000 data

Pengujian dilakukan pada tiga skenario:

1. Best Case: data tersusun descending.
2. Average Case: data diacak menggunakan seed Random(42).
3. Worst Case simulasi: data tersusun ascending.

Hasil pengujian disimpan pada:

```text
results/benchmark-results.csv
```

Sementara itu, hasil rekomendasi teknis disimpan pada:

```text
results/mini-adr.txt
```

---

## 6. Metodologi Pengujian

Pengujian dilakukan menggunakan `RunBenchmark.java` untuk membandingkan performa Shell Sort dan Merge Sort.

### Parameter Pengujian

| Parameter | Nilai |
|---|---|
| Algoritma | Shell Sort dan Merge Sort |
| Ukuran data | 100, 200, 400, 600, 800, 1.000 |
| Skenario | Best, Average, Worst |
| Warm-up | 5 kali |
| Sampel pengukuran | 20 sampel |
| Sorting per sampel | 10 kali |
| Metrik waktu | Milidetik (ms) |
| Metrik operasi | Jumlah perbandingan views |

### Skenario Pengujian

**Best Case**

Data disusun dalam urutan descending sehingga sudah sesuai dengan urutan yang diinginkan aplikasi.

**Average Case**

Data diacak menggunakan `Random(42)` agar pengujian dapat direproduksi dengan susunan input yang sama.

**Worst Case Simulasi**

Data disusun dalam urutan ascending, yaitu kebalikan dari urutan yang diinginkan.

Perlu diperhatikan bahwa ketiga skenario tersebut merupakan pola input pengujian. Skenario ascending tidak otomatis menjadi Worst Case matematis untuk setiap algoritma dan gap sequence.

Setelah proses sorting, hasil wajib divalidasi untuk memastikan setiap elemen memenuhi kondisi:

```text
views[i] >= views[i + 1]
```

Dengan demikian, kedua algoritma harus menghasilkan urutan descending yang benar.

---

## 7. Analisis Kompleksitas Algoritma

Kompleksitas algoritma digunakan untuk menggambarkan pertumbuhan jumlah operasi ketika ukuran input bertambah.

### 7.1 Shell Sort

Shell Sort menggunakan gap sequence:

```text
n/2, n/4, n/8, ..., 1
```

Kompleksitas teoritis yang digunakan dalam analisis proyek:

| Kondisi | Kompleksitas |
|---|---|
| Best Case | O(n log n) |
| Average Case | O(n^1.5) |
| Worst Case | O(n²) |
| Space Complexity | O(1) |

Kompleksitas Worst Case O(n²) menunjukkan bahwa jumlah operasi dapat meningkat secara kuadratik pada kondisi tertentu.

Sementara itu, ruang tambahan O(1) menunjukkan bahwa Shell Sort melakukan pengurutan langsung pada array utama tanpa membutuhkan array sementara berukuran n.

Catatan: Kompleksitas rata-rata Shell Sort merupakan pendekatan analisis yang bergantung pada gap sequence dan distribusi input.

### 7.2 Merge Sort

Merge Sort menggunakan pendekatan Divide and Conquer.

Persamaan rekursinya:

```text
T(n) = 2T(n/2) + cn
```

Keterangan:

- `2T(n/2)` menunjukkan dua proses pengurutan rekursif.
- `cn` menunjukkan biaya penggabungan elemen.
- `n` menunjukkan jumlah elemen yang diproses.

Dengan metode penyelesaian rekursi, diperoleh:

```text
T(n) = O(n log n)
```

Kompleksitas teoritis:

| Kondisi | Kompleksitas |
|---|---|
| Best Case | O(n log n) |
| Average Case | O(n log n) |
| Worst Case | O(n log n) |
| Space Complexity | O(n) |

Merge Sort mempunyai kompleksitas waktu yang konsisten pada ketiga kondisi karena proses pembagian dan penggabungan tetap dilakukan secara terstruktur.

Namun, implementasi proyek memiliki optimasi yang dapat melewati proses penggabungan ketika dua bagian sudah berada dalam urutan yang benar.

---

## 8. Ringkasan Hasil Pengujian

Pengujian dilakukan untuk mengetahui perbedaan performa Shell Sort dan Merge Sort berdasarkan waktu eksekusi serta jumlah perbandingan elemen.

### 8.1 Hasil Waktu Eksekusi

Satuan waktu: milidetik (ms).

| n | Shell Best | Merge Best | Shell Average | Merge Average | Shell Worst | Merge Worst |
|---:|---:|---:|---:|---:|---:|---:|
| 100 | 0.034207 | 0.004781 | 0.026098 | 0.021139 | 0.022979 | 0.017547 |
| 200 | 0.005366 | 0.004267 | 0.005180 | 0.097405 | 0.003805 | 0.010003 |
| 400 | 0.008582 | 0.004435 | 0.011342 | 0.014298 | 0.010318 | 0.010752 |
| 600 | 0.011494 | 0.004418 | 0.026800 | 0.024273 | 0.018915 | 0.019217 |
| 800 | 0.020291 | 0.043098 | 0.058531 | 0.037058 | 0.020886 | 0.038859 |
| 1.000 | 0.019078 | 0.008554 | 0.070088 | 0.045738 | 0.025476 | 0.031091 |

### 8.2 Hasil Jumlah Perbandingan

| n | Shell Best | Merge Best | Shell Average | Merge Average | Shell Worst | Merge Worst |
|---:|---:|---:|---:|---:|---:|---:|
| 100 | 503 | 99 | 714 | 583 | 622 | 422 |
| 200 | 1.203 | 199 | 1.707 | 1.390 | 1.481 | 919 |
| 400 | 2.803 | 399 | 4.305 | 3.135 | 3.482 | 1.923 |
| 600 | 4.804 | 599 | 6.809 | 5.132 | 5.911 | 3.116 |
| 800 | 6.403 | 799 | 10.463 | 7.155 | 7.991 | 4.031 |
| 1.000 | 8.006 | 999 | 11.845 | 9.325 | 9.946 | 5.233 |

### 8.3 Perbandingan pada 1.000 Data

| Skenario | Shell Sort | Merge Sort |
|---|---:|---:|
| Best Case (ms) | 0.019078 | 0.008554 |
| Average Case (ms) | 0.070088 | 0.045738 |
| Worst Case (ms) | 0.025476 | 0.031091 |
| Best Comparison | 8.006 | 999 |
| Average Comparison | 11.845 | 9.325 |
| Worst Comparison | 9.946 | 5.233 |

---

## 9. Analisis Perbandingan Kedua Algoritma

Berdasarkan hasil pengujian, Merge Sort menunjukkan keunggulan dari sisi jumlah perbandingan dan konsistensi kompleksitas waktu. Namun, Shell Sort tetap memiliki keunggulan dalam penggunaan memori dan mampu menghasilkan waktu eksekusi yang lebih rendah pada beberapa kondisi.

### 9.1 Analisis Best Case

Pada pengujian Best Case dengan 1.000 data, Shell Sort menghasilkan 8.006 perbandingan, sedangkan Merge Sort hanya menghasilkan 999 perbandingan.

Perbedaan ini terjadi karena implementasi Merge Sort memiliki optimasi yang dapat melewati proses penggabungan ketika kedua bagian array sudah berada dalam urutan yang benar.

Sementara itu, Shell Sort tetap menjalankan tahapan gap meskipun data sudah tersusun descending.

Dari sisi waktu, Merge Sort juga lebih cepat, yaitu 0.008554 ms dibandingkan Shell Sort sebesar 0.019078 ms.

Dengan demikian, Merge Sort unggul dalam jumlah perbandingan maupun waktu pada pengujian Best Case dengan 1.000 data.

### 9.2 Analisis Average Case

Pada Average Case dengan 1.000 data, Shell Sort membutuhkan 11.845 perbandingan, sedangkan Merge Sort membutuhkan 9.325 perbandingan.

Artinya, Merge Sort melakukan sekitar 21,27% lebih sedikit perbandingan.

Dari sisi waktu, Shell Sort membutuhkan 0.070088 ms, sedangkan Merge Sort membutuhkan 0.045738 ms.

Merge Sort menghasilkan waktu eksekusi sekitar 34,75% lebih rendah dibandingkan Shell Sort.

Hasil ini menunjukkan bahwa mekanisme Divide and Conquer memberikan keuntungan ketika data mempunyai susunan acak.

Hasil tersebut juga mendukung analisis teoritis bahwa Merge Sort mempunyai pertumbuhan O(n log n), sedangkan Shell Sort menggunakan acuan pertumbuhan rata-rata O(n^1.5).

### 9.3 Analisis Worst Case

Pada Worst Case simulasi dengan 1.000 data, Shell Sort menghasilkan 9.946 perbandingan, sedangkan Merge Sort menghasilkan 5.233 perbandingan.

Merge Sort melakukan sekitar 47,39% lebih sedikit perbandingan.

Namun, dari sisi waktu, Shell Sort membutuhkan 0.025476 ms, sedangkan Merge Sort membutuhkan 0.031091 ms.

Hal ini menunjukkan bahwa jumlah perbandingan yang lebih sedikit tidak selalu menghasilkan waktu eksekusi yang lebih cepat.

Merge Sort mempunyai overhead berupa pemanggilan rekursif, penggunaan array sementara, dan penyalinan elemen. Sebaliknya, Shell Sort melakukan pengurutan secara langsung pada array utama.

Pada ukuran dan kondisi pengujian tertentu, overhead tersebut dapat membuat Merge Sort membutuhkan waktu lebih besar.

### 9.4 Faktor yang Memengaruhi Hasil Benchmark

Perbedaan waktu pengujian tidak hanya dipengaruhi oleh kompleksitas algoritma, tetapi juga oleh beberapa faktor lain:

1. **Overhead rekursi:** Merge Sort membutuhkan pemanggilan fungsi secara berulang.
2. **Penggunaan memori:** Merge Sort membutuhkan array sementara untuk proses penggabungan.
3. **Penyalinan elemen:** Merge Sort melakukan pemindahan data ke dan dari array sementara.
4. **Optimasi JVM:** JIT Compiler dapat memengaruhi waktu eksekusi program Java.
5. **Aktivitas sistem operasi:** Proses lain yang berjalan dapat menyebabkan variasi pengukuran.
6. **Ukuran data:** Pada ukuran kecil, overhead implementasi dapat lebih terlihat dibandingkan keuntungan kompleksitas algoritma.

Terdapat anomali waktu pada Merge Sort untuk Average Case dengan 200 data dan Best Case dengan 800 data. Hasil tersebut perlu diperlakukan sebagai kemungkinan outlier pengukuran dan tidak dapat dijadikan dasar untuk menyimpulkan perubahan kompleksitas.

### 9.5 Perbandingan dengan Kompleksitas Teoritis

Secara teori, Merge Sort memiliki kompleksitas waktu O(n log n) pada semua kondisi. Sementara itu, Shell Sort mempunyai kompleksitas yang lebih bergantung pada gap sequence dan susunan data.

Hasil benchmark memperlihatkan bahwa Merge Sort memiliki jumlah perbandingan lebih rendah pada seluruh skenario pengujian. Pada Average Case dengan 1.000 data, Merge Sort juga memiliki waktu eksekusi yang lebih rendah.

Hasil tersebut sejalan dengan keunggulan teoritis Merge Sort, khususnya dalam menangani data yang semakin besar.

Walaupun demikian, hasil waktu aktual tidak selalu mengikuti urutan kompleksitas secara langsung. Hal ini disebabkan adanya overhead implementasi dan faktor lingkungan eksekusi.

### 9.6 Rekomendasi Algoritma

Berdasarkan hasil analisis, Merge Sort direkomendasikan sebagai algoritma utama pada aplikasi LinkedIn Job Sorter.

Pertimbangan pemilihan tersebut adalah:

1. Memiliki kompleksitas waktu O(n log n) pada Best, Average, dan Worst Case.
2. Menghasilkan jumlah perbandingan yang lebih rendah pada seluruh skenario pengujian.
3. Memiliki pertumbuhan performa yang lebih konsisten ketika ukuran data meningkat.
4. Lebih sesuai untuk aplikasi yang berpotensi mengolah jumlah lowongan pekerjaan yang semakin besar.

Shell Sort tetap dipertahankan sebagai algoritma pembanding karena memiliki keunggulan berupa penggunaan ruang tambahan O(1), tidak menggunakan rekursi, dan dapat memberikan waktu eksekusi yang kompetitif pada kondisi tertentu.

---

## 10. Kesimpulan

Berdasarkan implementasi dan pengujian yang telah dilakukan, Shell Sort dan Merge Sort memiliki karakteristik performa yang berbeda.

Shell Sort memiliki keunggulan dalam penggunaan memori karena hanya membutuhkan ruang tambahan O(1). Namun, kompleksitas Worst Case O(n²) membuat pertumbuhan pekerjaannya berpotensi meningkat lebih besar ketika jumlah data bertambah.

Merge Sort memiliki kompleksitas waktu O(n log n) pada Best, Average, dan Worst Case. Meskipun membutuhkan ruang tambahan O(n), algoritma ini menunjukkan jumlah perbandingan yang lebih rendah pada seluruh skenario benchmark.

Pada pengujian Average Case dengan 1.000 data, Merge Sort membutuhkan 9.325 perbandingan dan waktu 0.045738 ms, sedangkan Shell Sort membutuhkan 11.845 perbandingan dan waktu 0.070088 ms.

Dengan mempertimbangkan kompleksitas teoritis, jumlah perbandingan, dan hasil pengujian, Merge Sort dipilih sebagai algoritma pengurutan utama pada LinkedIn Job Sorter.

Keputusan ini didasarkan pada konsistensi pertumbuhan kompleksitas dan kesesuaiannya untuk menangani jumlah data yang berpotensi terus meningkat. Shell Sort tetap digunakan sebagai alternatif dan pembanding untuk mengevaluasi efisiensi penggunaan memori.

Pengujian selanjutnya disarankan menggunakan ukuran data yang lebih besar hingga mendekati keseluruhan dataset 40.000 baris untuk memperoleh gambaran performa yang lebih representatif.

---

## 11. Referensi

1. Arshkon. (2023–2024). *LinkedIn Job Postings 2023–2024 Dataset*. Kaggle.  
   https://www.kaggle.com/datasets/arshkon/linkedin-job-postings

2. Cormen, T. H., Leiserson, C. E., Rivest, R. L., & Stein, C. (2022). *Introduction to Algorithms* (4th ed.). MIT Press.

3. Sedgewick, R., & Wayne, K. (2011). *Algorithms* (4th ed.). Addison-Wesley.

4. Oracle. *Java Documentation*.  
   https://docs.oracle.com/en/java/

5. Kmal4li. (2026). *JobPostingsSort_AKA: LinkedIn Job Sorter*. GitHub.  
   https://github.com/Kmal4li/JobPostingsSort_AKA

6. Laporan Tugas 15. (2026). *Analisis dan Perbandingan Shell Sort dan Merge Sort pada LinkedIn Job Sorter*. Mata Kuliah Analisis Kompleksitas Algoritma, Telkom University.

# Job Postings Sorter

Aplikasi Java untuk mengurutkan lowongan kerja berdasarkan jumlah `views`
secara descending, serta membandingkan Shell Sort dan Merge Sort.

## Menjalankan aplikasi

Jalankan perintah dari folder utama proyek:

```powershell
javac -d out src\model\Job.java src\strategy\SortingStrategy.java src\strategy\ShellSort.java src\strategy\MergeSort.java src\service\CsvReader.java src\benchmark\RunBenchmark.java src\app\Main.java
java -cp out app.Main
```

Pilih menu **4** untuk menjalankan benchmark. Hasil pengujian disimpan di
`results\benchmark-results.csv`.

## Implementasi dan pengujian

- **Shell Sort** menggunakan perulangan dan gap yang dibagi dua.
- **Merge Sort** menggunakan rekursi untuk membagi data dan menggabungkannya.
- Keduanya mengimplementasikan `SortingStrategy`, sehingga aplikasi dapat
  memilih algoritma melalui interface yang sama.
- Pada saat aplikasi dibuka dan saat memilih menu sorting, algoritma memproses
  seluruh data pada dataset. Aplikasi menampilkan 10 lowongan teratas yang
  telah diurutkan berdasarkan `views` secara menurun.
- Benchmark menguji ukuran 100, 200, 400, 600, 800, dan 1000 pada tiga
  skenario: data terurut menurun, data yang diacak dengan seed tetap, dan data
  berurutan terbalik sebagai simulasi worst case.
- Setiap pengujian memvalidasi bahwa hasil terurut menurun. Benchmark mencatat
  waktu eksekusi dan jumlah perbandingan antar-`views`; hasilnya juga
  divisualisasikan sebagai grafik teks di terminal.

Skenario input adalah pola pengujian, bukan jaminan worst case matematis untuk
setiap algoritma. Kompleksitas Shell Sort bergantung pada urutan gap yang
digunakan.

## Kompleksitas teori

| Algoritma | Best case | Average case | Worst case | Ruang tambahan |
|---|---|---|---|---|
| Shell Sort (gap dibagi dua) | O(n log n) | O(n^1.5) | O(n^2) | O(1) |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) | O(n) |

Benchmark menampilkan kompleksitas teori setelah bagian **Ukuran Data: 1000**,
lalu membandingkannya dengan jumlah perbandingan aktual. Nilai teori adalah
acuan pertumbuhan, bukan prediksi jumlah perbandingan atau waktu yang harus
sama persis dengan hasil pengukuran.

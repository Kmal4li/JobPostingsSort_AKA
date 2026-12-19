package benchmark;

import model.Job;
import strategy.MergeSort;
import strategy.ShellSort;
import strategy.SortingStrategy;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class RunBenchmark {

    private static final int[] DATA_SIZES = {
        100, 200, 400, 600, 800, 1000
    };

    // Pemanasan agar pengukuran awal tidak terlalu dipengaruhi optimasi JVM.
    private static final int WARMUP_RUNS = 5;

    // Jumlah pengulangan pengukuran untuk setiap kombinasi pengujian.
    private static final int MEASURED_RUNS = 20;

    // Setiap pengukuran menjalankan sorting beberapa kali.
    private static final int SORTS_PER_SAMPLE = 10;

    private static final ArrayList<Result> results = new ArrayList<>();

    // Menyimpan hasil satu kombinasi algoritma, skenario, dan ukuran data.
    static class Result {
        String algorithm;
        String scenario;
        int dataSize;
        double averageTime;
        long comparisons;

        Result(String algorithm, String scenario, int dataSize,
               double averageTime, long comparisons) {
            this.algorithm = algorithm;
            this.scenario = scenario;
            this.dataSize = dataSize;
            this.averageTime = averageTime;
            this.comparisons = comparisons;
        }
    }

    public static void runBenchmark(ArrayList<Job> sourceData) {

        if (sourceData == null || sourceData.isEmpty()) {
            System.out.println("Dataset kosong! Benchmark dibatalkan.");
            return;
        }

        int largestSize = DATA_SIZES[DATA_SIZES.length - 1];

        if (sourceData.size() < largestSize) {
            System.out.println("Benchmark dibatalkan.");
            System.out.println("Jumlah data sumber: " + sourceData.size());
            System.out.println("Minimal data yang dibutuhkan: " + largestSize);
            return;
        }

        results.clear();

        System.out.println("\n==============================================================");
        System.out.println("                    SORTING BENCHMARK");
        System.out.println("==============================================================");
        System.out.println("Jumlah data sumber : " + sourceData.size());
        System.out.println("Ukuran pengujian   : " + Arrays.toString(DATA_SIZES));
        System.out.println("Algoritma          : Shell Sort dan Merge Sort");
        System.out.println("Skenario           : Best Case, Average Case, Worst Case");
        //System.out.println("Warm-up            : " + WARMUP_RUNS + " kali");
        //System.out.println("Pengulangan        : " + MEASURED_RUNS + " sampel x " + SORTS_PER_SAMPLE + " sorting");
        System.out.println("Waktu ditampilkan  : Rata-rata waktu eksekusi (ms)");

        File folder = new File("results");

        if (!folder.exists() && !folder.mkdirs()) {
            System.out.println("Gagal membuat folder results.");
            return;
        }

        String filePath = "results/benchmark-results.csv";

        try (PrintWriter writer = new PrintWriter(
                new FileWriter(filePath))) {

            writer.println(
                "Algorithm,Scenario,Data Size,Average Time (ms),"
                + "Comparisons,Theoretical Best,Theoretical Average,"
                + "Theoretical Worst"
            );

            for (int size : DATA_SIZES) {

                Job[] baseData = createData(sourceData, size);

                Job[] bestCase = createBestCase(baseData);
                Job[] averageCase = createAverageCase(baseData);
                Job[] worstCase = createWorstCase(bestCase);

                System.out.println("\n");
                System.out.println("==============================================================");
                System.out.println("UKURAN DATA: " + size);
                System.out.println("==============================================================");

                printTableHeader();

                runTest("Shell Sort", "Best Case", bestCase, writer);
                runTest("Merge Sort", "Best Case", bestCase, writer);

                runTest("Shell Sort", "Average Case", averageCase, writer);
                runTest("Merge Sort", "Average Case", averageCase, writer);

                runTest("Shell Sort", "Worst Case", worstCase, writer);
                runTest("Merge Sort", "Worst Case", worstCase, writer);

                printTableBorder();
            }

        } catch (IOException e) {
            System.out.println(
                "Gagal menyimpan benchmark: " + e.getMessage()
            );
            return;
        }

        System.out.println("\nBenchmark selesai!");
        System.out.println("Hasil CSV: " + filePath);

        printGrowthComparison();
        printExecutionGraphs();
        printTheoreticalComplexities();
        //printADR();
        //saveADR();
    }

    // Mengambil data pertama sesuai ukuran pengujian.
    private static Job[] createData(ArrayList<Job> sourceData, int size) {

        Job[] data = new Job[size];

        for (int i = 0; i < size; i++) {
            data[i] = sourceData.get(i);
        }

        return data;
    }

    // Best Case: data sudah terurut descending berdasarkan views.
    private static Job[] createBestCase(Job[] original) {

        Job[] data = original.clone();
        new ShellSort().sort(data);

        return data;
    }

    // Average Case: data diacak dengan seed tetap agar hasil dapat diulang.
    private static Job[] createAverageCase(Job[] original) {

        Job[] data = original.clone();
        List<Job> list = Arrays.asList(data);

        Collections.shuffle(list, new Random(42));

        return data;
    }

    // Worst Case simulasi: membalik data yang sudah terurut descending.
    private static Job[] createWorstCase(Job[] bestCase) {

        Job[] data = bestCase.clone();

        for (int i = 0; i < data.length / 2; i++) {
            Job temp = data[i];
            data[i] = data[data.length - 1 - i];
            data[data.length - 1 - i] = temp;
        }

        return data;
    }

    // Menjalankan warm-up, pengukuran berulang, lalu mencatat hasilnya.
    private static void runTest(
            String algorithm,
            String scenario,
            Job[] original,
            PrintWriter writer) {

        // Warm-up tidak dimasukkan ke waktu hasil benchmark.
        for (int i = 0; i < WARMUP_RUNS; i++) {

            Job[] data = original.clone();
            SortingStrategy strategy = createStrategy(algorithm);

            strategy.sort(data);
            validateResult(data, algorithm);
        }

        long totalNanos = 0;
        long comparisons = 0;

        // Pengukuran dilakukan berulang agar hasil waktu lebih stabil.
        for (int sample = 0; sample < MEASURED_RUNS; sample++) {

            for (int repetition = 0;
                 repetition < SORTS_PER_SAMPLE;
                 repetition++) {

                Job[] data = original.clone();
                SortingStrategy strategy = createStrategy(algorithm);

                long startTime = System.nanoTime();
                strategy.sort(data);
                long endTime = System.nanoTime();

                totalNanos += endTime - startTime;

                validateResult(data, algorithm);
                comparisons = strategy.getComparisons();
            }
        }

        int totalSorts = MEASURED_RUNS * SORTS_PER_SAMPLE;

        double averageTime =
            (totalNanos / (double) totalSorts) / 1_000_000.0;

        Result result = new Result(
            algorithm,
            scenario,
            original.length,
            averageTime,
            comparisons
        );

        results.add(result);

        System.out.printf(
            Locale.US,
            "| %-12s | %-12s | %12d | %12.4f |%n",
            algorithm,
            scenario,
            comparisons,
            averageTime
        );

        String[] complexity = getTheoreticalComplexities(algorithm);

        writer.printf(
            Locale.US,
            "%s,%s,%d,%.6f,%d,%s,%s,%s%n",
            algorithm,
            scenario,
            original.length,
            averageTime,
            comparisons,
            complexity[0],
            complexity[1],
            complexity[2]
        );
    }

    private static SortingStrategy createStrategy(String algorithm) {

        if (algorithm.equals("Shell Sort")) {
            return new ShellSort();
        }

        return new MergeSort();
    }

    // Memastikan hasil sorting benar sebelum hasilnya dicatat.
    private static void validateResult(Job[] data, String algorithm) {

        if (!isSortedDescending(data)) {
            throw new IllegalStateException(
                algorithm + " gagal mengurutkan data secara descending."
            );
        }
    }

    private static boolean isSortedDescending(Job[] jobs) {

        for (int i = 1; i < jobs.length; i++) {
            if (jobs[i - 1].getViews() < jobs[i].getViews()) {
                return false;
            }
        }

        return true;
    }

    private static void printTableHeader() {

        printTableBorder();

        System.out.printf(
            "| %-12s | %-12s | %12s | %12s |%n",
            "Algoritma",
            "Skenario",
            "Perbandingan",
            "Waktu (ms)"
        );

        printTableBorder();
    }

    private static void printTableBorder() {
        System.out.println(
            "+--------------+--------------+--------------+--------------+"
        );
    }

    // Menampilkan acuan pertumbuhan teori dan perbandingan aktual.
    private static void printGrowthComparison() {

        System.out.println("\n==============================================================");
        System.out.println("             ANALISIS TEORI VS HASIL AKTUAL");
        System.out.println("                    (AVERAGE CASE)");
        System.out.println("==============================================================");

        System.out.printf(
            "%-7s %-17s %-16s %-18s %-16s%n",
            "Data",
            "Shell n^1.5",
            "Shell aktual",
            "Merge n log2 n",
            "Merge aktual"
        );

        for (int size : DATA_SIZES) {

            long shellActual = getComparisons(
                "Shell Sort", "Average Case", size
            );

            long mergeActual = getComparisons(
                "Merge Sort", "Average Case", size
            );

            double shellReference = Math.pow(size, 1.5);
            double mergeReference =
                size * (Math.log(size) / Math.log(2));

            System.out.printf(
                Locale.US,
                "%-7d %-17.2f %-16d %-18.2f %-16d%n",
                size,
                shellReference,
                shellActual,
                mergeReference,
                mergeActual
            );
        }

        System.out.println("\nKeterangan:");
        System.out.println(
            "- n^1.5 adalah acuan pertumbuhan average case Shell Sort "
            + "dengan gap sequence n/2, n/4, ..., 1."
        );
        System.out.println(
            "- n log2 n adalah acuan pertumbuhan kompleksitas Merge Sort."
        );
        System.out.println(
            "- Shell aktual dan Merge aktual adalah jumlah perbandingan "
            + "elemen views yang dihitung saat benchmark."
        );
        System.out.println(
            "- Nilai teori merupakan acuan pertumbuhan, bukan jumlah "
            + "perbandingan yang harus sama persis dengan hasil aktual."
        );
    }

    private static long getComparisons(
            String algorithm, String scenario, int size) {

        Result result = findResult(algorithm, scenario, size);

        return result == null ? 0 : result.comparisons;
    }

    private static double getTime(
            String algorithm, String scenario, int size) {

        Result result = findResult(algorithm, scenario, size);

        return result == null ? 0 : result.averageTime;
    }

    private static Result findResult(
            String algorithm, String scenario, int size) {

        for (Result result : results) {
            if (result.algorithm.equals(algorithm)
                    && result.scenario.equals(scenario)
                    && result.dataSize == size) {
                return result;
            }
        }

        return null;
    }

    // Grafik Shell Sort dan Merge Sort ditampilkan pada bagian terpisah.
    private static void printExecutionGraphs() {

        printAlgorithmGraphs("Shell Sort");
        printAlgorithmGraphs("Merge Sort");
    }

    private static void printAlgorithmGraphs(String algorithm) {

        String[] scenarios = {
            "Best Case",
            "Average Case",
            "Worst Case"
        };

        System.out.println("\n==============================================================");
        System.out.println("GRAFIK WAKTU EKSEKUSI - " + algorithm.toUpperCase());
        System.out.println("==============================================================");

        for (String scenario : scenarios) {

            System.out.println("\n" + scenario);
            System.out.println("Setiap # mewakili waktu relatif.");

            double maxTime = 0;

            for (int size : DATA_SIZES) {
                double time = getTime(algorithm, scenario, size);

                if (time > maxTime) {
                    maxTime = time;
                }
            }

            for (int size : DATA_SIZES) {
                double time = getTime(algorithm, scenario, size);
                printBar(size, time, maxTime);
            }
        }

        System.out.println("\nSumbu X: Ukuran data");
        System.out.println("Sumbu Y: Rata-rata waktu eksekusi (ms)");
    }

    private static void printBar(
            int size, double time, double maxTime) {

        int barLength = 0;

        if (maxTime > 0) {
            barLength = Math.max(
                1, (int) Math.round((time / maxTime) * 30)
            );
        }

        System.out.printf(
            Locale.US,
            "  %4d | %-30s %.4f ms%n",
            size,
            "#".repeat(barLength),
            time
        );
    }

    private static void printTheoreticalComplexities() {

        System.out.println("\n==============================================================");
        System.out.println("                  KOMPLEKSITAS TEORI");
        System.out.println("==============================================================");

        System.out.println("Shell Sort (gap: n/2, n/4, ..., 1):");
        System.out.println("  Best Case    : O(n log n)");
        System.out.println("  Average Case : O(n^1.5)");
        System.out.println("  Worst Case   : O(n^2)");

        System.out.println("\nMerge Sort:");
        System.out.println("  Best Case    : O(n log n)");
        System.out.println("  Average Case : O(n log n)");
        System.out.println("  Worst Case   : O(n log n)");

        System.out.println(
            "\nSkenario Worst Case pada program menggunakan data "
            + "ascending sebagai simulasi urutan terbalik."
        );
    }

    private static String[] getTheoreticalComplexities(
            String algorithm) {

        if (algorithm.equals("Shell Sort")) {
            return new String[] {
                "O(n log n)",
                "O(n^1.5)",
                "O(n^2)"
            };
        }

        return new String[] {
            "O(n log n)",
            "O(n log n)",
            "O(n log n)"
        };
    }
    /*
    private static String getADRText() {

        return """
        ==============================================================
                   MINI ARCHITECTURE DECISION RECORD
        ==============================================================

        Judul:
        Pemilihan Algoritma Sorting LinkedIn Job Sorter

        1. CONTEXT

        Aplikasi LinkedIn Job Sorter membutuhkan algoritma untuk
        mengurutkan lowongan pekerjaan berdasarkan jumlah views.

        Algoritma yang dibandingkan adalah Shell Sort dan Merge Sort.
        Pengujian menggunakan enam ukuran data, yaitu 100, 200, 400,
        600, 800, dan 1000, dengan tiga skenario pengujian.

        Waktu eksekusi diukur melalui warm-up dan pengulangan.
        Hasil yang dicatat adalah rata-rata waktu eksekusi dan
        jumlah perbandingan elemen.

        2. DECISION

        Merge Sort dipilih sebagai algoritma utama untuk pengurutan
        data lowongan pekerjaan.

        Shell Sort tetap menjadi alternatif untuk dibandingkan
        berdasarkan hasil waktu eksekusi dan jumlah perbandingan.

        3. REASONS

        Merge Sort:
        - Kompleksitas waktu O(n log n) pada semua kasus.
        - Memiliki pertumbuhan waktu yang lebih konsisten secara teori.
        - Hasil aktual dapat dibandingkan melalui waktu dan jumlah
          perbandingan pada setiap skenario.

        Shell Sort:
        - Menggunakan gap sequence n/2, n/4, ..., 1.
        - Kompleksitas rata-rata acuan O(n^1.5).
        - Kompleksitas worst case O(n^2).

        4. CONSEQUENCES

        Merge Sort:
        - Cocok ketika konsistensi kompleksitas waktu menjadi prioritas.
        - Memerlukan proses pembagian dan penggabungan data.

        Shell Sort:
        - Memiliki implementasi yang relatif sederhana.
        - Performa dipengaruhi oleh gap sequence yang digunakan.

        5. CONCLUSION

        Merge Sort direkomendasikan sebagai algoritma utama karena
        memiliki kompleksitas waktu O(n log n) pada best, average,
        dan worst case.

        Hasil benchmark digunakan untuk melihat perbedaan waktu
        eksekusi dan jumlah perbandingan aktual antara kedua algoritma.

        Shell Sort tetap diuji sebagai algoritma pembanding untuk
        mengetahui performanya pada berbagai ukuran dan skenario data.
        ==============================================================
        """;
    }

    private static void printADR() {
        System.out.println("\n" + getADRText());
    }

    private static void saveADR() {

        String filePath = "results/mini-adr.txt";

        try (PrintWriter writer = new PrintWriter(
                new FileWriter(filePath))) {

            writer.print(getADRText());
            System.out.println("ADR disimpan di: " + filePath);

        } catch (IOException e) {
            System.out.println(
                "Gagal menyimpan ADR: " + e.getMessage()
            );
        }
    }

    */
}

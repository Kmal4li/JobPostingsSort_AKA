package benchmark;

import model.Job;
import strategy.*;

import java.io.*;
import java.util.*;

public class RunBenchmark {

    private static final int[] DATA_SIZES = {
        100, 200, 400, 600, 800, 1000
    };

    private static ArrayList<Result> results = new ArrayList<>();

    // Menyimpan hasil satu pengujian
    static class Result {
        String algorithm;
        String scenario;
        int dataSize;
        double time;
        long comparisons;

        Result(String algorithm, String scenario, int dataSize,
                double time, long comparisons) {

            this.algorithm = algorithm;
            this.scenario = scenario;
            this.dataSize = dataSize;
            this.time = time;
            this.comparisons = comparisons;
        }
    }

    public static void runBenchmark(ArrayList<Job> sourceData) {

        if (sourceData == null || sourceData.isEmpty()) {
            System.out.println("Dataset kosong! Benchmark dibatalkan.");
            return;
        }

        results.clear();

        System.out.println("\n==================================");
        System.out.println("       SORTING BENCHMARK");
        System.out.println("==================================");

        System.out.println("Jumlah data sumber: " + sourceData.size());

        if (sourceData.size() < 1000) {
            System.out.println(
                "PERINGATAN: Dataset kurang dari 1000 data."
            );
            System.out.println(
                "Beberapa data pengujian akan menggunakan data berulang."
            );
        }

        File folder = new File("results");

        if (!folder.exists()) {
            folder.mkdirs();
        }

        String filePath = "results/benchmark-results.csv";

        try (PrintWriter writer = new PrintWriter(
                new FileWriter(filePath))) {

            writer.println(
                "Algorithm,Scenario,Data Size,Time (ms),Comparisons,Theoretical n log n"
            );

            for (int size : DATA_SIZES) {

                Job[] baseData = createData(sourceData, size);

                Job[] bestCase = createBestCase(baseData);
                Job[] averageCase = createAverageCase(baseData);
                Job[] worstCase = createWorstCase(baseData);

                System.out.println("\nUkuran Data: " + size);

                runTest(
                    "Shell Sort", "Best Case",
                    bestCase, new ShellSort(), writer
                );

                runTest(
                    "Merge Sort", "Best Case",
                    bestCase, new MergeSort(), writer
                );

                runTest(
                    "Shell Sort", "Average Case",
                    averageCase, new ShellSort(), writer
                );

                runTest(
                    "Merge Sort", "Average Case",
                    averageCase, new MergeSort(), writer
                );

                runTest(
                    "Shell Sort", "Worst Case",
                    worstCase, new ShellSort(), writer
                );

                runTest(
                    "Merge Sort", "Worst Case",
                    worstCase, new MergeSort(), writer
                );
            }

        } catch (IOException e) {
            System.out.println("Gagal menyimpan benchmark: "
                    + e.getMessage());
            return;
        }

        System.out.println("\nBenchmark selesai!");
        System.out.println("Hasil CSV: " + filePath);

        printGrowthComparison();
        printExecutionGraphs();
        printADR();

        saveADR();
    }

    // Membuat data sesuai ukuran pengujian
    private static Job[] createData(
            ArrayList<Job> sourceData, int size) {

        Job[] data = new Job[size];

        for (int i = 0; i < size; i++) {
            data[i] = sourceData.get(i % sourceData.size());
        }

        return data;
    }

    // Best Case: data terurut menggunakan Shell Sort
    private static Job[] createBestCase(Job[] original) {

        Job[] data = original.clone();

        new ShellSort().sort(data);

        return data;
    }

    // Average Case: data diacak
    private static Job[] createAverageCase(Job[] original) {

        Job[] data = original.clone();

        List<Job> list = Arrays.asList(data);

        Collections.shuffle(list, new Random(42));

        return data;
    }

    // Worst Case simulasi: membalik urutan data
    private static Job[] createWorstCase(Job[] original) {

        Job[] data = createBestCase(original);

        for (int i = 0; i < data.length / 2; i++) {

            Job temp = data[i];

            data[i] = data[data.length - 1 - i];

            data[data.length - 1 - i] = temp;
        }

        return data;
    }

    // Menjalankan dan mencatat satu pengujian
    private static void runTest(
            String algorithm,
            String scenario,
            Job[] original,
            SortingStrategy strategy,
            PrintWriter writer) {

        Job[] data = original.clone();

        long startTime = System.nanoTime();

        strategy.sort(data);

        long endTime = System.nanoTime();

        double executionTime =
                (endTime - startTime) / 1_000_000.0;

        long comparisons = strategy.getComparisons();

        Result result = new Result(
            algorithm,
            scenario,
            data.length,
            executionTime,
            comparisons
        );

        results.add(result);

        System.out.printf(
            Locale.US,
            "%-12s | %-12s | Time: %9.4f ms | Comparisons: %d%n",
            algorithm,
            scenario,
            executionTime,
            comparisons
        );

        double theoretical = data.length
                * (Math.log(data.length) / Math.log(2));

        writer.printf(
            Locale.US,
            "%s,%s,%d,%.6f,%d,%.4f%n",
            algorithm,
            scenario,
            data.length,
            executionTime,
            comparisons,
            theoretical
        );
    }

    // Membandingkan pertumbuhan Average Case dengan n log n
    private static void printGrowthComparison() {

        System.out.println("\n==============================================");
        System.out.println(" PERBANDINGAN PERTUMBUHAN ALGORITMA");
        System.out.println("==============================================");

        System.out.println(
            "Average Case dibandingkan dengan acuan n log2 n"
        );

        System.out.printf(
            "%-8s %-12s %-12s %-12s%n",
            "Data", "n log2 n", "Shell Sort", "Merge Sort"
        );

        for (int size : DATA_SIZES) {

            long shell = getComparisons(
                "Shell Sort", "Average Case", size
            );

            long merge = getComparisons(
                "Merge Sort", "Average Case", size
            );

            double theoretical = size
                    * (Math.log(size) / Math.log(2));

            System.out.printf(
                Locale.US,
                "%-8d %-12.2f %-12d %-12d%n",
                size, theoretical, shell, merge
            );
        }

        System.out.println("\nKeterangan:");
        System.out.println("- n log2 n adalah acuan pertumbuhan Merge Sort.");
        System.out.println("- Shell Sort bergantung pada gap sequence.");
        System.out.println("- Angka comparisons merupakan hasil pengujian aktual.");
        System.out.println(
            "- n log2 n bukan jumlah perbandingan aktual Merge Sort."
        );
    }

    // Mengambil jumlah perbandingan berdasarkan algoritma dan skenario
    private static long getComparisons(
            String algorithm, String scenario, int size) {

        for (Result result : results) {

            if (result.algorithm.equals(algorithm)
                    && result.scenario.equals(scenario)
                    && result.dataSize == size) {

                return result.comparisons;
            }
        }

        return 0;
    }

    // Menampilkan grafik waktu eksekusi di terminal
    private static void printExecutionGraphs() {

        String[] scenarios = {
            "Best Case",
            "Average Case",
            "Worst Case"
        };

        System.out.println("\n==============================================");
        System.out.println(" GRAFIK WAKTU EKSEKUSI VS UKURAN DATA");
        System.out.println("==============================================");

        for (String scenario : scenarios) {

            System.out.println("\n" + scenario);
            System.out.println("Setiap # mewakili waktu relatif.");

            double maxTime = 0;

            for (Result result : results) {
                if (result.scenario.equals(scenario)
                        && result.time > maxTime) {
                    maxTime = result.time;
                }
            }

            for (int size : DATA_SIZES) {

                double shell = getTime(
                    "Shell Sort", scenario, size
                );

                double merge = getTime(
                    "Merge Sort", scenario, size
                );

                printBar("Shell", size, shell, maxTime);
                printBar("Merge", size, merge, maxTime);
            }
        }

        System.out.println("\nSumbu X: Ukuran data");
        System.out.println("Sumbu Y: Waktu eksekusi (ms)");
    }

    private static double getTime(
            String algorithm, String scenario, int size) {

        for (Result result : results) {

            if (result.algorithm.equals(algorithm)
                    && result.scenario.equals(scenario)
                    && result.dataSize == size) {

                return result.time;
            }
        }

        return 0;
    }

    private static void printBar(
            String algorithm, int size,
            double time, double maxTime) {

        int barLength = 0;

        if (maxTime > 0) {
            barLength = (int) Math.round(
                (time / maxTime) * 30
            );
        }

        System.out.printf(
            Locale.US,
            "%-5s %4d | %-30s %.4f ms%n",
            algorithm,
            size,
            "#".repeat(barLength),
            time
        );
    }

    // Isi mini ADR
    private static String getADRText() {

        return """
        ==============================================
                   MINI ARCHITECTURE DECISION RECORD
        ==============================================

        Judul:
        Pemilihan Algoritma Sorting LinkedIn Job Sorter

        1. CONTEXT
        Aplikasi membutuhkan algoritma untuk mengurutkan
        lowongan pekerjaan berdasarkan jumlah views.

        Algoritma yang dibandingkan adalah Shell Sort
        dan Merge Sort menggunakan enam ukuran data
        serta tiga skenario pengujian.

        2. DECISION
        Merge Sort dipilih sebagai algoritma utama
        untuk data yang terus bertambah besar.

        Shell Sort tetap menjadi alternatif ketika
        penggunaan memori tambahan menjadi pertimbangan.

        3. REASONS

        Merge Sort:
        - Kompleksitas waktu O(n log n).
        - Performa lebih terprediksi pada data besar.
        - Membutuhkan memori tambahan O(n).

        Shell Sort:
        - Pengurutan dilakukan secara in-place.
        - Kompleksitas ruang tambahan O(1).
        - Performa bergantung pada gap sequence.

        4. CONSEQUENCES

        Keuntungan Merge Sort:
        - Cocok untuk data berukuran besar.
        - Kompleksitas waktu O(n log n).

        Kekurangan Merge Sort:
        - Membutuhkan memori tambahan.

        Keuntungan Shell Sort:
        - Lebih hemat memori tambahan.
        - Tidak membutuhkan array sementara berukuran n.

        Kekurangan Shell Sort:
        - Performa dipengaruhi gap sequence.

        5. CONCLUSION

        Merge Sort direkomendasikan sebagai algoritma
        utama apabila jumlah data terus bertambah.

        Shell Sort tetap layak digunakan sebagai alternatif
        ketika efisiensi penggunaan memori menjadi prioritas.

        Keputusan ini mempertimbangkan kompleksitas waktu,
        penggunaan memori, dan hasil benchmark.
        ==============================================
        """;
    }

    // Menampilkan ADR ke terminal
    private static void printADR() {

        System.out.println("\n" + getADRText());
    }

    // Menyimpan ADR ke file TXT
    private static void saveADR() {

        String filePath = "results/mini-adr.txt";

        try (PrintWriter writer = new PrintWriter(
                new FileWriter(filePath))) {

            writer.print(getADRText());

            System.out.println("ADR disimpan di: " + filePath);

        } catch (IOException e) {

            System.out.println("Gagal menyimpan ADR: "
                    + e.getMessage());
        }
    }
}

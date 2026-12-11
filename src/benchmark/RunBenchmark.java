package benchmark;

import model.Job;
import strategy.*;
import java.io.*;
import java.util.*;

public class RunBenchmark {

    private static final int[] DATA_SIZES = {
        100, 200, 400, 600, 800, 1000
    };

    public static void runBenchmark(ArrayList<Job> sourceData) {

        System.out.println("\n==================================");
        System.out.println("       SORTING BENCHMARK");
        System.out.println("==================================");

        File folder = new File("results");

        if (!folder.exists()) {
            folder.mkdirs();
        }

        String filePath = "results/benchmark-results.csv";

        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {

            writer.println(
                "Algorithm,Scenario,Data Size,Time (ms),Comparisons"
            );

            for (int size : DATA_SIZES) {

                Job[] baseData = createData(sourceData, size);

                // Membuat tiga skenario pengujian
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

            System.out.println("\nBenchmark selesai!");
            System.out.println("Hasil disimpan di: " + filePath);

        } catch (IOException e) {
            System.out.println("Gagal menyimpan hasil benchmark: "
                    + e.getMessage());
        }
    }

    private static Job[] createData(
            ArrayList<Job> sourceData, int size) {

        Job[] data = new Job[size];

        for (int i = 0; i < size; i++) {
            data[i] = sourceData.get(i % sourceData.size());
        }

        return data;
    }

    private static Job[] createBestCase(Job[] original) {

        Job[] data = original.clone();

        ShellSort sorter = new ShellSort();
        sorter.sort(data);

        return data;
    }

    private static Job[] createAverageCase(Job[] original) {

        Job[] data = original.clone();

        List<Job> list = Arrays.asList(data);

        Collections.shuffle(list, new Random(42));

        return data;
    }

    private static Job[] createWorstCase(Job[] original) {

        Job[] data = createBestCase(original);

        // Membalik urutan data menjadi ascending
        for (int i = 0; i < data.length / 2; i++) {

            Job temp = data[i];

            data[i] = data[data.length - 1 - i];

            data[data.length - 1 - i] = temp;
        }

        return data;
    }

    private static void runTest(
            String algorithm,
            String scenario,
            Job[] original,
            SortingStrategy strategy,
            PrintWriter writer) {

        // Salinan agar data asli tidak berubah
        Job[] data = original.clone();

        long startTime = System.nanoTime();

        strategy.sort(data);

        long endTime = System.nanoTime();

        double executionTime =
                (endTime - startTime) / 1_000_000.0;

        long comparisons = strategy.getComparisons();

        System.out.printf(
            "%-12s | %-12s | Time: %10.4f ms | Comparisons: %d%n",
            algorithm,
            scenario,
            executionTime,
            comparisons
        );

        writer.printf(
            Locale.US,
            "%s,%s,%d,%.6f,%d%n",
            algorithm,
            scenario,
            data.length,
            executionTime,
            comparisons
        );
    }
}
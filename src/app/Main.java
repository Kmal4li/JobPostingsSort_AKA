package app;

import model.Job;
import service.CsvReader;
import strategy.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

import benchmark.RunBenchmark;

public class Main {

    private static final int DISPLAY_LIMIT = 10;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String filePath = "dataset/postings.csv";

        // baca datasetnya
        ArrayList<Job> jobList = CsvReader.readCSV(filePath);

        if (jobList.isEmpty()) {
            System.out.println("Data lowongan kerja tidak tersedia.");
            input.close();
            return;
        }

        // Urutkan seluruh dataset dari views terbanyak, lalu tampilkan 10 teratas.
        Job[] sortedJobs = jobList.toArray(new Job[0]);
        new MergeSort().sort(sortedJobs);

        ArrayList<Job> displayedJobs = new ArrayList<>();
        for (int i = 0; i < Math.min(DISPLAY_LIMIT, sortedJobs.length); i++) {
            displayedJobs.add(sortedJobs[i]);
        }

        System.out.println("==================================");
        System.out.println("       LINKEDIN JOB SORTER");
        System.out.println("==================================");
        System.out.println("Jumlah data: " + jobList.size());

        boolean running = true;

        while (running) {

            System.out.println("\n===== MENU UTAMA =====");
            System.out.println("1. Lihat daftar lowongan");
            System.out.println("2. Urutkan menggunakan Shell Sort");
            System.out.println("3. Urutkan menggunakan Merge Sort");
            System.out.println("4. Jalankan Benchmark");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");

            String choice = input.nextLine();

            if (choice.equals("1")) {

                displayJobs(displayedJobs);

            } else if (choice.equals("2")) {

                runSorting(jobList, new ShellSort());

            } else if (choice.equals("3")) {

                runSorting(jobList, new MergeSort());

            } else if (choice.equals("4")) {

                RunBenchmark.runBenchmark(jobList);

            } else if (choice.equals("5")) {

                running = false;
                System.out.println("Terima kasih!");

            } else {

                System.out.println("Pilihan tidak valid!");
            }
        }
    }

    private static void displayJobs(ArrayList<Job> jobs) {

        System.out.println("\n===== DAFTAR LOWONGAN =====");
        printJobsTable(jobs.toArray(new Job[0]));
        System.out.println("\nJumlah data yang ditampilkan: " + jobs.size());
    }

    private static void printJobsTable(Job[] jobs) {

        int viewsWidth = "Views".length();
        int titleWidth = "Judul".length();
        int companyWidth = "Perusahaan".length();
        int locationWidth = "Lokasi".length();

        for (Job job : jobs) {
            viewsWidth = Math.max(viewsWidth, String.valueOf(job.getViews()).length());
            titleWidth = Math.max(titleWidth, job.getTitle().length());
            companyWidth = Math.max(companyWidth, job.getCompanyName().length());
            locationWidth = Math.max(locationWidth, job.getLocation().length());
        }

        String border = "+"
                + "-".repeat(viewsWidth + 2) + "+"
                + "-".repeat(titleWidth + 2) + "+"
                + "-".repeat(companyWidth + 2) + "+"
                + "-".repeat(locationWidth + 2) + "+";
        String headerFormat = "| %-"
                + viewsWidth + "s | %-"
                + titleWidth + "s | %-"
                + companyWidth + "s | %-"
                + locationWidth + "s |%n";
        String rowFormat = "| %"
                + viewsWidth + "d | %-"
                + titleWidth + "s | %-"
                + companyWidth + "s | %-"
                + locationWidth + "s |%n";

        System.out.println(border);
        System.out.printf(headerFormat, "Views", "Judul", "Perusahaan", "Lokasi");
        System.out.println(border);

        for (Job job : jobs) {
            System.out.printf(
                    rowFormat,
                    job.getViews(),
                    job.getTitle(),
                    job.getCompanyName(),
                    job.getLocation()
            );
        }

        System.out.println(border);
    }

    private static void runSorting(
            ArrayList<Job> jobList,
            SortingStrategy strategy) {

        // Urutkan seluruh data agar hasil tidak dibatasi sebelum proses sorting.
        Job[] jobs = jobList.toArray(new Job[0]);

        long startTime = System.nanoTime();

        strategy.sort(jobs);

        long endTime = System.nanoTime();

        double executionTime = (endTime - startTime) / 1_000_000.0;

        System.out.println("\n===== HASIL SORTING: "
                + strategy.getClass().getSimpleName()
                + " (views menurun) =====");
        int displayCount = Math.min(DISPLAY_LIMIT, jobs.length);
        printJobsTable(Arrays.copyOf(jobs, displayCount));

        System.out.println("\nRingkasan:");
        System.out.printf("  Algoritma           : %s%n",
                strategy.getClass().getSimpleName());
        System.out.printf("  Jumlah data          : %d%n", jobs.length);
        System.out.printf("  Jumlah perbandingan  : %,d%n",
                strategy.getComparisons());
        System.out.printf("  Waktu eksekusi       : %.4f ms%n", executionTime);
    }
}

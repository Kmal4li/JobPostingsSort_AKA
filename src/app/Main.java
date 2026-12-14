package app;

import model.Job;
import service.CsvReader;
import strategy.*;

import java.util.ArrayList;
import java.util.Scanner;

import benchmark.RunBenchmark;

public class Main {

    private static final int DISPLAY_LIMIT = 10;

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String filePath = "dataset/postings.csv";

        // Membaca seluruh dataset
        ArrayList<Job> jobList = CsvReader.readCSV(filePath);

        if (jobList.isEmpty()) {
            System.out.println("Data lowongan kerja tidak tersedia.");
            input.close();
            return;
        }

        // Mengambil maksimal 10 data pertama untuk ditampilkan dan diurutkan
        ArrayList<Job> displayedJobs = new ArrayList<>(
            jobList.subList(0, Math.min(DISPLAY_LIMIT, jobList.size()))
        );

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

                runSorting(displayedJobs, new ShellSort());

            } else if (choice.equals("3")) {

                runSorting(displayedJobs, new MergeSort());

            } else if (choice.equals("4")) {

                RunBenchmark.runBenchmark(jobList);

            } else if (choice.equals("5")) {

                running = false;
                System.out.println("Terima kasih!");

            } else {

                System.out.println("Pilihan tidak valid!");
            }
        }

        input.close();
    }

    private static void displayJobs(ArrayList<Job> jobs) {

        System.out.println("\n===== DAFTAR LOWONGAN =====");

        for (int i = 0; i < jobs.size(); i++) {

            Job job = jobs.get(i);

            System.out.println("\n" + (i + 1) + ". " + job.getTitle());
            System.out.println("   Company : " + job.getCompanyName());
            System.out.println("   Location: " + job.getLocation());
            System.out.println("   Views   : " + job.getViews());
        }

        System.out.println("\nJumlah data yang ditampilkan: " + jobs.size());
    }

    private static void runSorting(
            ArrayList<Job> jobList,
            SortingStrategy strategy) {

        // Membuat salinan agar data asli tidak berubah
        Job[] jobs = jobList.toArray(new Job[0]);

        long startTime = System.nanoTime();

        strategy.sort(jobs);

        long endTime = System.nanoTime();

        double executionTime = (endTime - startTime) / 1_000_000.0;

        System.out.println("\n===== HASIL SORTING =====");

        for (int i = 0; i < jobs.length; i++) {

            System.out.println((i + 1) + ". "
                    + jobs[i].getTitle()
                    + " | " + jobs[i].getCompanyName()
                    + " | " + jobs[i].getLocation()
                    + " | Views: " + jobs[i].getViews());
        }

        System.out.println("\nAlgoritma: "
                + strategy.getClass().getSimpleName());

        System.out.println("Jumlah data: " + jobs.length);

        System.out.println("Jumlah perbandingan: "
                + strategy.getComparisons());

        System.out.printf("Waktu eksekusi: %.4f ms%n", executionTime);
    }
}

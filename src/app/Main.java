package app;

import model.Job;
import service.CsvReader;
import strategy.*;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String filePath = "data/linkedin_job_postings.csv";

        ArrayList<Job> jobList = CsvReader.readCSV(filePath);

        if (jobList.isEmpty()) {
            System.out.println("Data lowongan kerja tidak tersedia.");
            return;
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

                displayJobs(jobList);

            } else if (choice.equals("2")) {

                runSorting(jobList, new ShellSort());

            } else if (choice.equals("3")) {

                runSorting(jobList, new MergeSort());

            } else if (choice.equals("4")) {

                BenchmarkRunner.runBenchmark(jobList);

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

        int limit = Math.min(jobs.size(), 20);

        for (int i = 0; i < limit; i++) {

            Job job = jobs.get(i);

            System.out.println((i + 1) + ". " + job.getTitle());
            System.out.println("   Company : " + job.getCompanyName());
            System.out.println("   Views   : " + job.getViews());
        }

        System.out.println("\nMenampilkan " + limit + " dari "
                + jobs.size() + " lowongan.");
    }

    private static void runSorting(
            ArrayList<Job> jobList,
            SortingStrategy strategy) {

        Job[] jobs = jobList.toArray(new Job[0]);

        long startTime = System.nanoTime();

        strategy.sort(jobs);

        long endTime = System.nanoTime();

        double executionTime = (endTime - startTime) / 1_000_000.0;

        System.out.println("\n===== HASIL SORTING =====");

        for (int i = 0; i < Math.min(jobs.length, 20); i++) {

            System.out.println((i + 1) + ". "
                    + jobs[i].getTitle()
                    + " | " + jobs[i].getCompanyName()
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
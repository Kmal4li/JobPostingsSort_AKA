package service;

import model.Job;
import java.io.*;
import java.util.*;

public class CsvReader {

    public static ArrayList<Job> readCSV(String filePath) {

        ArrayList<Job> jobs = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new FileReader(filePath))) {

            String header = reader.readLine();

            if (header == null) {
                System.out.println("File CSV kosong!");
                return jobs;
            }

            String[] columns = parseCSVLine(header);

            int titleIndex = -1;
            int companyIndex = -1;
            int viewsIndex = -1;

            for (int i = 0; i < columns.length; i++) {

                String column = columns[i].trim()
                        .replace("\uFEFF", "")
                        .toLowerCase();

                if (column.equals("title")) {
                    titleIndex = i;
                } else if (column.equals("company_name")) {
                    companyIndex = i;
                } else if (column.equals("views")) {
                    viewsIndex = i;
                }
            }

            if (titleIndex == -1 || companyIndex == -1 || viewsIndex == -1) {
                System.out.println("Kolom dataset tidak ditemukan!");
                return jobs;
            }

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = parseCSVLine(line);

                int requiredIndex = Math.max(
                        titleIndex,
                        Math.max(companyIndex, viewsIndex)
                );

                if (data.length <= requiredIndex) {
                    continue;
                }

                String title = data[titleIndex].trim();
                String company = data[companyIndex].trim();
                String viewsText = data[viewsIndex].trim();

                try {
                    int views = 0;

                    if (!viewsText.isEmpty()) {
                        views = Integer.parseInt(
                                viewsText.replace(",", "")
                        );
                    }

                    jobs.add(new Job(title, company, views));

                } catch (NumberFormatException e) {
                    // Lewati baris dengan nilai views yang tidak valid.
                }
            }

        } catch (IOException e) {
            System.out.println("Gagal membaca file: " + e.getMessage());
        }

        return jobs;
    }

    private static String[] parseCSVLine(String line) {

        ArrayList<String> result = new ArrayList<>();
        StringBuilder value = new StringBuilder();

        boolean insideQuotes = false;

        for (int i = 0; i < line.length(); i++) {

            char c = line.charAt(i);

            if (c == '"') {

                if (insideQuotes && i + 1 < line.length()
                        && line.charAt(i + 1) == '"') {

                    value.append('"');
                    i++;

                } else {
                    insideQuotes = !insideQuotes;
                }

            } else if (c == ',' && !insideQuotes) {

                result.add(value.toString());
                value.setLength(0);

            } else {
                value.append(c);
            }
        }

        result.add(value.toString());

        return result.toArray(new String[0]);
    }
}
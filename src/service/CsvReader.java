
package service;

import model.Job;
import java.io.*;
import java.util.*;

public class CsvReader {

    public static ArrayList<Job> readCSV(String filePath) {

        ArrayList<Job> jobs = new ArrayList<>();

        try (PushbackReader reader = new PushbackReader(
                new BufferedReader(new FileReader(filePath)), 1)) {

            // Membaca header CSV
            ArrayList<String> header = readRecord(reader);

            if (header == null) {
                System.out.println("File CSV kosong!");
                return jobs;
            }

            int titleIndex = -1;
            int companyIndex = -1;
            int locationIndex = -1;
            int viewsIndex = -1;

            // Mencari posisi kolom berdasarkan nama header
            for (int i = 0; i < header.size(); i++) {

                String column = header.get(i)
                        .replace("\uFEFF", "")
                        .trim()
                        .toLowerCase();

                if (column.equals("title")) {
                    titleIndex = i;
                } else if (column.equals("company_name")) {
                    companyIndex = i;
                } else if (column.equals("location")) {
                    locationIndex = i;
                } else if (column.equals("views")) {
                    viewsIndex = i;
                }
            }

            // Memastikan kolom ditemukan
            if (titleIndex == -1 || companyIndex == -1
                    || locationIndex == -1 || viewsIndex == -1) {

                System.out.println("Kolom CSV tidak lengkap!");
                return jobs;
            }

            // Membaca seluruh data CSV
            ArrayList<String> data;

            while ((data = readRecord(reader)) != null) {

                int maxIndex = Math.max(
                        Math.max(titleIndex, companyIndex),
                        Math.max(locationIndex, viewsIndex)
                );

                if (data.size() <= maxIndex) {
                    continue;
                }

                String title = data.get(titleIndex).trim();
                String company = data.get(companyIndex).trim();
                String location = data.get(locationIndex).trim();
                String viewsText = data.get(viewsIndex).trim();

                // Lewati data jika judul kosong
                if (title.isEmpty()) {
                    continue;
                }

                // Jika perusahaan kosong
                if (company.isEmpty()) {
                    company = "Unknown";
                }

                // Mengubah views menjadi integer
                int views = 0;

                if (!viewsText.isEmpty()) {
                    try {
                        views = (int) Double.parseDouble(
                                viewsText.replace(",", "").trim()
                        );
                    } catch (NumberFormatException e) {
                        views = 0;
                    }
                }

                // Menambahkan data ke ArrayList
                jobs.add(new Job(
                        title,
                        company,
                        location,
                        views
                ));
            }

        } catch (IOException e) {
            System.out.println("Gagal membaca file: " + e.getMessage());
        }

        return jobs;
    }

    // Membaca satu record CSV, termasuk teks multiline
    private static ArrayList<String> readRecord(PushbackReader reader)
            throws IOException {

        ArrayList<String> record = new ArrayList<>();
        StringBuilder value = new StringBuilder();

        boolean insideQuotes = false;
        boolean hasData = false;

        int current;

        while ((current = reader.read()) != -1) {

            char c = (char) current;
            hasData = true;

            if (c == '"') {

                if (insideQuotes) {
                    int next = reader.read();

                    if (next == '"') {
                        value.append('"');
                    } else {
                        insideQuotes = false;

                        if (next != -1) {
                            reader.unread(next);
                        }
                    }

                } else {
                    insideQuotes = true;
                }

            } else if (c == ',' && !insideQuotes) {

                record.add(value.toString());
                value.setLength(0);

            } else if ((c == '\n' || c == '\r') && !insideQuotes) {

                if (c == '\r') {
                    int next = reader.read();

                    if (next != '\n' && next != -1) {
                        reader.unread(next);
                    }
                }

                record.add(value.toString());
                return record;

            } else {
                value.append(c);
            }
        }

        if (!hasData && record.isEmpty() && value.length() == 0) {
            return null;
        }

        record.add(value.toString());

        return record;
    }
}

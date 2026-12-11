package strategy;

import model.Job;

public class MergeSort implements SortingStrategy {

    private long comparisons;

    @Override
    public void sort(Job[] jobs) {

        comparisons = 0;

        if (jobs.length <= 1) {
            return;
        }

        Job[] temp = new Job[jobs.length];

        mergeSort(jobs, temp, 0, jobs.length - 1);
    }

    private void mergeSort(
            Job[] jobs,
            Job[] temp,
            int left,
            int right) {

        if (left >= right) {
            return;
        }

        int mid = left + (right - left) / 2;

        mergeSort(jobs, temp, left, mid);
        mergeSort(jobs, temp, mid + 1, right);

        comparisons++;
        if (jobs[mid].getViews() >= jobs[mid + 1].getViews()) {
            return;
        }

        merge(jobs, temp, left, mid, right);
    }

    private void merge(
            Job[] jobs,
            Job[] temp,
            int left,
            int mid,
            int right) {

        int i = left;
        int j = mid + 1;
        int k = left;

        // Membandingkan kedua bagian
        while (i <= mid && j <= right) {

            comparisons++;

            if (jobs[i].getViews() >= jobs[j].getViews()) {

                temp[k] = jobs[i];
                i++;

            } else {

                temp[k] = jobs[j];
                j++;
            }

            k++;
        }

        // Menyalin sisa bagian kiri
        while (i <= mid) {

            temp[k] = jobs[i];

            i++;
            k++;
        }

        // Menyalin sisa bagian kanan
        while (j <= right) {

            temp[k] = jobs[j];

            j++;
            k++;
        }

        // Mengembalikan hasil ke array utama
        for (int x = left; x <= right; x++) {
            jobs[x] = temp[x];
        }
    }

    @Override
    public long getComparisons() {
        return comparisons;
    }
}

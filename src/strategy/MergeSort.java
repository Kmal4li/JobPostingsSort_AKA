package strategy;

import model.Job;

public class MergeSort implements SortingStrategy {

    private long comparisons;

    @Override
    public void sort(Job[] jobs) {
        comparisons = 0;

        if (jobs.length > 1) {
            mergeSort(jobs, new Job[jobs.length], 0, jobs.length - 1);
        }
    }

    private void mergeSort(Job[] jobs, Job[] temp, int left, int right) {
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

        System.arraycopy(jobs, left, temp, left, right - left + 1);

        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {
            comparisons++;

            if (temp[i].getViews() >= temp[j].getViews()) {
                jobs[k++] = temp[i++];
            } else {
                jobs[k++] = temp[j++];
            }
        }

        while (i <= mid) {
            jobs[k++] = temp[i++];
        }
    }

    @Override
    public long getComparisons() {
        return comparisons;
    }
}
package strategy;

import model.Job;

public class MergeSort implements SortingStrategy {

    private long comparisons;

    @Override
    public void sort(Job[] jobs) {
        comparisons = 0;

        if (jobs.length > 1) {
            mergeSort(jobs, 0, jobs.length - 1);
        }
    }

    private void mergeSort(Job[] jobs, int left, int right) {

        if (left < right) {

            int mid = (left + right) / 2;

            mergeSort(jobs, left, mid);
            mergeSort(jobs, mid + 1, right);

            merge(jobs, left, mid, right);
        }
    }

    private void merge(Job[] jobs, int left, int mid, int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        Job[] leftArray = new Job[n1];
        Job[] rightArray = new Job[n2];

        for (int i = 0; i < n1; i++) {
            leftArray[i] = jobs[left + i];
        }

        for (int j = 0; j < n2; j++) {
            rightArray[j] = jobs[mid + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        while (i < n1 && j < n2) {

            comparisons++;

            if (leftArray[i].getViews() >= rightArray[j].getViews()) {
                jobs[k] = leftArray[i];
                i++;
            } else {
                jobs[k] = rightArray[j];
                j++;
            }

            k++;
        }

        while (i < n1) {
            jobs[k] = leftArray[i];
            i++;
            k++;
        }

        while (j < n2) {
            jobs[k] = rightArray[j];
            j++;
            k++;
        }
    }

    @Override
    public long getComparisons() {
        return comparisons;
    }
}
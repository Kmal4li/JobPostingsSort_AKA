package strategy;

import model.Job;

public class ShellSort implements SortingStrategy {

    private long comparisons;

    @Override
    public void sort(Job[] jobs) {
        comparisons = 0;

        int n = jobs.length;

        for (int gap = n / 2; gap > 0; gap /= 2) {

            for (int i = gap; i < n; i++) {

                Job temp = jobs[i];
                int j = i;

                while (j >= gap) {
                    comparisons++;

                    if (jobs[j - gap].getViews() < temp.getViews()) {
                        jobs[j] = jobs[j - gap];
                        j -= gap;
                    } else {
                        break;
                    }
                }

                jobs[j] = temp;
            }
        }
    }

    @Override
    public long getComparisons() {
        return comparisons;
    }
}
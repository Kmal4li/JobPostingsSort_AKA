package strategy;

import model.Job;

public interface SortingStrategy {

    void sort(Job[] jobs);

    long getComparisons();
}

package com.devmaster.lesson01.tight_loosely_coupling;

import java.util.Arrays;

// Loosely coupling
interface SortAlgorithm {
    void sort(int[] array);
}

class LooselyBubbleSortAlgorithm implements SortAlgorithm {
    @Override
    public void sort(int[] array) {
        System.out.println("Sorted using bubble sort algorithm");
        Arrays.stream(array).sorted().forEach(System.out::println);
    }
}

public class LooselyCoupledService {
    private SortAlgorithm sortAlgorithm;

    public LooselyCoupledService() {
    }

    public LooselyCoupledService(SortAlgorithm sortAlgorithm) {
        this.sortAlgorithm = sortAlgorithm;
    }

    public void complexBusiness(int[] array) {
        sortAlgorithm.sort(array);
    }

    public static void main(String[] args) {
        SortAlgorithm sortAlgorithm = new LooselyBubbleSortAlgorithm();
        LooselyCoupledService looselyCoupledService = new LooselyCoupledService(sortAlgorithm);
        looselyCoupledService.complexBusiness(new int[]{11, 21, 13, 42, 15});
    }
}

package com.martinatanasov.algorithms;

final public class BubbleSort implements BaseAlgorithm {

    /// Sorts the given array using Bubble Sort.
    ///
    /// @param array the input array
    /// @return the sorted array
    @Override
    public int[] sort(int[] array) {
        if (array == null || array.length <= 1) {
            return array; // Nothing to sort
        }

        int n = array.length;
        boolean swapped;

        // Outer loop for each pass
        for (int i = 0; i < n - 1; i++) {
            swapped = false;

            // Inner loop for adjacent comparisons
            for (int j = 0; j < n - 1 - i; j++) {
                if (array[j] > array[j + 1]) {
                    // Swap elements
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;

                    swapped = true;
                }
            }
            // If no swaps in this pass, array is already sorted
            if (!swapped) {
                break;
            }
        }
        return array;
    }

}

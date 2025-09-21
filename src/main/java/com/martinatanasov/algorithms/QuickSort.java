package com.martinatanasov.algorithms;

final public class QuickSort implements BaseAlgorithm {

    /// Sorts the given array using QuickSort.
    ///
    /// @param array the input array
    /// @return the sorted array
    @Override
    public int[] sort(int[] array) {
        if (array == null || array.length <= 1) {
            return array; // Do nothing
        }

        quickSort(array, 0, array.length - 1);
        // Return modified reference of the "array"
        return array;
    }

    /// Recursive QuickSort method.
    ///
    /// @param array the array to sort
    /// @param low   starting index
    /// @param high  ending index
    private void quickSort(int[] array, int low, int high) {
        if (low < high) {
            int partitionIndex = partition(array, low, high);

            quickSort(array, low, partitionIndex - 1);
            quickSort(array, partitionIndex + 1, high);
        }
    }

    /// Partitions the array around a pivot element.
    ///
    /// @param array the array
    /// @param low   the starting index
    /// @param high  the ending index (pivot is chosen here)
    /// @return the partition index
    private int partition(int[] array, int low, int high) {
        int pivot = array[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (array[j] <= pivot) {
                i++;
                swap(array, i, j);
            }
        }

        swap(array, i + 1, high);
        return i + 1;
    }

    /// Swaps two elements in the array.
    ///
    /// @param array the array
    /// @param i     first index
    /// @param j     second index
    private void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

}

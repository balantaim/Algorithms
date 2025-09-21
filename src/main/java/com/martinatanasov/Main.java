package com.martinatanasov;


import com.martinatanasov.algorithms.BubbleSort;
import com.martinatanasov.algorithms.QuickSort;

import java.util.Arrays;

public class Main {

    private final static BubbleSort bubbleSort = new BubbleSort();
    private final static QuickSort quickSort = new QuickSort();

    static void main() {
        // Run algorithms on a platform thread
        runAvailableAlgorithms();
        // Run algorithms on a virtual threads
        runAvailableAlgorithmsWithVirtualThreads();
    }

    private static void runAvailableAlgorithms() {
        printThreadInfo();
        startQuickSort();
        startBubbleSort();
    }

    private static int[] getIntegerArray() {
        return new int[]{2, 3, 1, 9, 14, 2, 0, -7, 1, 213123, -545242, 1, 99};
    }

    private static void startQuickSort() {
        final long initialTime = System.nanoTime();

        // Print initial data
        IO.println("Unsorted array: " + Arrays.toString(getIntegerArray()));
        // Sort the data via Quick Sort and Print final result
        IO.println("Sorted array: " + Arrays.toString(quickSort.sort(getIntegerArray())));
        // Print the duration time in milliseconds
        IO.println("Algorithm: Quick Sort, Finished after: " + ((System.nanoTime() - initialTime) / 1_000) + "\n");
    }

    private static void startBubbleSort() {
        final long initialTime = System.nanoTime();

        // Print initial data
        IO.println("Unsorted array: " + Arrays.toString(getIntegerArray()));
        // Sort the data via Bubble Sort and Print final result
        IO.println("Sorted array: " + Arrays.toString(bubbleSort.sort(getIntegerArray())));
        // Print the duration time in milliseconds
        IO.println("Algorithm: Bubble Sort, Finished after: " + ((System.nanoTime() - initialTime) / 1_000) + "\n");
    }

    private static void runAvailableAlgorithmsWithVirtualThreads() {
        try {
            Thread.Builder builder = Thread.ofVirtual().name("worker-", 0);

            Runnable task = () -> {
                runAvailableAlgorithms();
            };

            // name "worker-0"
            Thread customThread = builder.start(task);
            customThread.join();
            IO.println(customThread.getName() + " terminated\n");
        } catch (InterruptedException e) {
            IO.println("Error: " + e);
        }
    }

    private static void printThreadInfo() {
        IO.println(
                "Thread ID: " + Thread.currentThread().threadId() + ", Virtual: " + String.valueOf(
                        Thread.currentThread().isVirtual()
                ).toUpperCase()
        );
    }

}

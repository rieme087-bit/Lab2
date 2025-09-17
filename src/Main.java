import java.util.Random;
import java.util.Arrays;

class SortingExperiment {

    // Sorting
    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    public static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }

    public static void heapSort(int[] arr) {
        int n = arr.length;


        for (int i = n / 2 - 1; i >= 0; i--) heapify(arr, n, i);


        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            heapify(arr, i, 0);
        }
    }

    private static void heapify(int[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest]) largest = left;
        if (right < n && arr[right] > arr[largest]) largest = right;

        if (largest != i) {
            int swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;
            heapify(arr, n, largest);
        }
    }

    // Random Gen
    public static int[] generateRandomArray(int size) {
        Random random = new Random();
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(1_000_000);
        }
        return array;
    }


    public static long timeSorting(int[] arr, String method) {
        int[] copy = Arrays.copyOf(arr, arr.length); // sort a copy
        long startTime = System.nanoTime();

        switch (method.toLowerCase()) {
            case "insertion": insertionSort(copy); break;
            case "selection": selectionSort(copy); break;
            case "heap": heapSort(copy); break;
            case "java": Arrays.sort(copy); break;
            default: throw new IllegalArgumentException("Unknown sort method");
        }

        long endTime = System.nanoTime();
        return (endTime - startTime) / 1_000_000; // milliseconds
    }


    public static void main(String[] args) {
        int[] sizes = {10000, 50000, 100000}; // adjust for larger experiments
        String[] methods = {"insertion", "selection", "heap", "java"};
        int runsPerSize = 3; // average multiple runs

        for (int size : sizes) {
            System.out.println("Array size: " + size);
            int[] arr = generateRandomArray(size);

            for (String method : methods) {
                long totalTime = 0;
                for (int run = 0; run < runsPerSize; run++) {
                    totalTime += timeSorting(arr, method);
                }
                long avgTime = totalTime / runsPerSize;
                System.out.println(method + " sort average time: " + avgTime + " ms");
            }
            System.out.println("---------------------------");
        }
    }
}
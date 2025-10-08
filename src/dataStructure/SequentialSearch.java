package dataStructure;

public class SequentialSearch {

    public int[] sequentialSearch(int[] arr, int target) {
        int iterations = 0;

        for (int i = 0; i < arr.length; i++) {
            iterations++;
            if (arr[i] == target) {
                return new int[] { i, iterations };
            }
        }

        // Jika tidak ditemukan
        return new int[] { -1, iterations };
    }
}
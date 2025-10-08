package dataStructure;

public class BubbleSort {

    public int[] bubbleSort(int[] arr, int iterations) {
        // Jika iterasi negatif, kembalikan array tanpa perubahan
        if (iterations < 0) {
            return arr;
        }

        int[] result = arr.clone(); // Hindari mengubah array asli
        int n = result.length;

        // Lakukan iterasi bubble sort sebanyak 'iterations' kali
        for (int i = 0; i < iterations; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1; j++) {
                if (result[j] > result[j + 1]) {
                    // Tukar elemen
                    int temp = result[j];
                    result[j] = result[j + 1];
                    result[j + 1] = temp;
                    swapped = true;
                }
            }
            // Jika tidak ada pertukaran, array sudah terurut
            if (!swapped) {
                break;
            }
        }

        return result;
    }
}
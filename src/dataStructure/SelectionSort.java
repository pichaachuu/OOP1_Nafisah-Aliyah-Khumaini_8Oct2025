package dataStructure;

public class SelectionSort {

    public int[] selectionSort(int[] arr, int iterations) {
        // Jika iterasi negatif, kembalikan array tanpa perubahan
        if (iterations < 0) {
            return arr;
        }

        int[] result = arr.clone(); // Hindari mengubah array asli
        int n = result.length;

        // Lakukan iterasi selection sort sebanyak 'iterations' kali
        for (int i = 0; i < Math.min(iterations, n - 1); i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (result[j] < result[minIndex]) {
                    minIndex = j;
                }
            }
            // Tukar elemen terkecil ke posisi i
            int temp = result[i];
            result[i] = result[minIndex];
            result[minIndex] = temp;
        }

        return result;
    }
}
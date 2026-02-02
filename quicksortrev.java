public class quicksortrev {
    
    public static void quicksort(int[] array, int low, int high) {
        if (low < high) {
            
            int pivotIndex = partition(array, low, high);
            
            quicksort(array, low, pivotIndex - 1);
            quicksort(array, pivotIndex + 1, high);
        }
    }

    
    private static int partition(int[] array, int low, int high) {
        int pivot = array[high]; 
        int i = low - 1; 

        for (int j = low; j < high; j++) {
            
            if (array[j] >= pivot) {
                
                i++;
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }

        // Swap array[i + 1] and array[high] (or pivot)
        int temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;

        return i + 1; // Return the partitioning index
    }

    // Main method to test the quicksort implementation
    public static void main(String[] args) {
        int[] array = {10, 7, 8, 9, 1, 5};
        int n = array.length;

        System.out.println("Unsorted array:");
        printArray(array);

        quicksort(array, 0, n - 1);

        System.out.println("Sorted array:");
        printArray(array);
    }

    // Method to print the elements of the array
    private static void printArray(int[] array) {
        for (int value : array) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
    
}

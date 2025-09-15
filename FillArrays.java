import java.util.*;

public class FillArrays {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        Random rand = new Random();
        
        int[] sizes = {10, 100, 1000, 10000, 100000};

        // print header once
        System.out.printf("%-10s%-15s%-15s%-30s%-20s%n", 
                          "Size", "fillArray", "printList", "linearSearch", "smallestKth");

        for (int size : sizes) {
            int[] arr = new int[size];

            // fill array 
            fillArray(arr, rand);

            // print array sample
            String sample = printList(arr);
            
            // linear search
            int key = rand.nextInt(1, 20);
            int index = linearSearch(arr, key);
            String searchResult = "Key: " + key + " -> " + index;

            // smallest kth
            int k = Math.min(5, size);
            int kth = smallestKth(arr, k);
            String kthResult = "kth: " + k + " -> " + kth;
            
            // print analysis row
            System.out.printf("%-10d%-15s%-15s%-30s%-20s%n", 
                              size, "done", sample, searchResult, kthResult);
        }
    }

    public static void fillArray(int[] arr, Random rand) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(1, 20);
        }
    }

    public static String printList(int[] arr) {
        StringBuilder sb = new StringBuilder();
        int limit = Math.min(5, arr.length);
        for (int i = 0; i < limit; i++) {
            sb.append(arr[i]).append(" "); // space for readability
        }
        return sb.toString().trim();
    }

    public static int linearSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static int smallestKth(int[] arr, int k) {
        int[] copy = Arrays.copyOf(arr, arr.length); 
        Arrays.sort(copy);
        return copy[k - 1];
    }
}

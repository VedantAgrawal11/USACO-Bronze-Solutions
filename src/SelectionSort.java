import java.util.Scanner;
public class SelectionSort {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int [] arr = new int [n];
        for(int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        printArray(arr);
        for(int i = 0; i < n; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[min]) {
                    min = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
            if (i < n - 1) {
                printArray(arr);
            }
        }
    }
    public static void printArray(int [] arr) {
        for(int i = 0; i < arr.length-1; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println(arr[arr.length-1]);
    }
}
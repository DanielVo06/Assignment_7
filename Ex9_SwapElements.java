package Lec6;

import java.util.Arrays;
import java.util.Scanner;

public class Ex9_SwapElements {

    public static void swap(int[] arr, int index1, int index2) {
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();

        int[] array = new int[n];
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

        System.out.println("Original array: " + Arrays.toString(array));

        System.out.print("Enter first index to swap: ");
        int index1 = sc.nextInt();
        System.out.print("Enter second index to swap: ");
        int index2 = sc.nextInt();
        swap(array, index1, index2);

        System.out.println("Array after swap: " + Arrays.toString(array));
    }
}

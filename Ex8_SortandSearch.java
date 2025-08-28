package Lec6;

import java.util.Arrays;
import java.util.Scanner;

public class Ex8_SortandSearch {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] arr = new int[5];
        System.out.println("Enter 5 integer: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = scanner.nextInt();
        }
        Arrays.sort(arr);
        System.out.println("Sorted Array: " + Arrays.toString(arr));
        System.out.println("Enter a number to find: ");
        int x = scanner.nextInt();
        int index = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            System.out.println("The number " + x + " was found at index " + index + ".");
        } else {
            System.out.println("The number " + x + " was not found in the array.");
        }
    }
}

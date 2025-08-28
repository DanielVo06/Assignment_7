package Lec6;

import java.util.Scanner;

public class Ex1_FindMaxMin {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " integers: ");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        int maxNumber = arr[0];
        int minNumber = arr[0];

        for (int i = 1; i < n; i++) {
            if (arr[i] > maxNumber) {
                maxNumber = arr[i];
            } else {
                minNumber = arr[i];
            }
        }

        System.out.println("The maximum value is: " + maxNumber);
        System.out.println("The mixumim value is: " + minNumber);
    }
}

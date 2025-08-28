package Lec6;

import java.util.ArrayList;

public class Ex5_FilterEvenNumbers {

    public static ArrayList<Integer> getEvenNumbers(int[] arr) {
        ArrayList<Integer> evenList = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                evenList.add(arr[i]);
            }
        }
        return evenList;
    }

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8};
        ArrayList<Integer> result = getEvenNumbers(numbers);
        System.out.print("ArrayList containing even numbers: ");
        System.out.println(result);
    }
}

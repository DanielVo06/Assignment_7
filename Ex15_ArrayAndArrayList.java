package Lec6;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Arrays;

public class Ex15_ArrayAndArrayList {
    public static ArrayList<String> arrayToArrayList(String[] arr) {
        ArrayList<String> list = new ArrayList<>();
        for (String s : arr) list.add(s);
        return list;
    }

    public static String[] arrayListToArray(ArrayList<String> list) {
        String[] arr = new String[list.size()];
        return list.toArray(arr);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of strings in array: ");
        int n = sc.nextInt();
        sc.nextLine(); 
        String[] arr = new String[n];
        System.out.println("Enter " + n + " strings:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextLine();

        ArrayList<String> list = arrayToArrayList(arr);
        System.out.println("ArrayList: " + list);

        System.out.print("Enter number of strings in ArrayList: ");
        int m = sc.nextInt();
        sc.nextLine();
        ArrayList<String> newList = new ArrayList<>();
        System.out.println("Enter " + m + " strings:");
        for (int i = 0; i < m; i++) newList.add(sc.nextLine());

        String[] newArr = arrayListToArray(newList);
        System.out.println("Array: " + Arrays.toString(newArr));
    }
}

package Lec6;

import java.util.ArrayList;
import java.util.Scanner;

public class Ex14_RemoveElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        System.out.print("Enter number of elements in the list: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        for (int i = list.size() - 1; i >= 0; i--) {
            if (list.get(i) > 50) list.remove(i);
        }

        System.out.println("List after removing elements > 50: " + list);
    }
}

package Lec6;

import java.util.Scanner;
import java.util.ArrayList;

public class Ex7_RemoveDuplicateElements {

    public static ArrayList<Integer> removeDup(ArrayList<Integer> list) {
        ArrayList<Integer> result = new ArrayList<>();

        for (int i = 0; i < list.size(); i++) {
            int value = list.get(i);
            if (!result.contains(value)) {
                result.add(value);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();
        System.out.println("Nhap so luong phan tu: ");
        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("Nhap phan tu thu " + (i + 1) + ": ");
            numbers.add(scanner.nextInt());
        }
        ArrayList<Integer> k = removeDup(numbers);
        System.out.println("Danh sach sau khi loai bo: " + k);
    }
}

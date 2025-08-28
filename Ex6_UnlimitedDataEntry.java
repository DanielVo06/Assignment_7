package Lec6;

import java.util.ArrayList;
import java.util.Scanner;

public class Ex6_UnlimitedDataEntry {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();
        int sum = 0;
        int n;

        System.out.println("Enter integers (enter -1 to stop): ");

        while (true) {
            n = scanner.nextInt();
            if (n == -1) {
                break;
            }
            numbers.add(n);
            sum += n;
        }

        System.out.println("Numbers entered: " + numbers);
        System.out.println("The sum is: " + sum);
    }
}

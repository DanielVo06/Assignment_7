package Lec6;

import java.util.Scanner;
public class Ex2_ReverseArray
{
    public static void ReverseArray(int[] arr)
    {
        int n = arr.length;
        for(int i = 0; i < n / 2; i++)
        {
            int temp =  arr[i];
            arr[i] = arr [n - 1 - i];
            arr[n -1 - i] = temp;
        }
    }
    
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number: ");
        int n = scanner.nextInt();
        
        int[] arr = new int[n];
        System.out.println("Enter the elements of the array: ");
        for(int i = 0; i < n; i++)
        {
            arr[i] = scanner.nextInt();
        }
        ReverseArray(arr);
        System.out.println("Array after reversal: ");
        for(int i = 0; i < n; i++)
        {
            System.out.println(arr[i] + " ");
        }
        System.out.println();
    }
}

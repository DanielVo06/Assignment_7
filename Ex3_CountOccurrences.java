package Lec6;

import java.util.Scanner;
public class Ex3_CountOccurrences
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the size: ");
        int n = scanner.nextInt();
        
        int[] arr = new int[n];
        System.out.println("Enter the elements: ");
        for(int i=0; i<n; i++)
        {
            arr[i]=scanner.nextInt();
        }
        System.out.println("Enter X: ");
        int x = scanner.nextInt();
        
        int count = 0;
        for(int i=0; i<n; i++)
        {
            if(arr[i] == x)
            {
                count++;
            }
        }
        System.out.println("The numbers " + x +" appears " + count +" times.");
    }
}
        
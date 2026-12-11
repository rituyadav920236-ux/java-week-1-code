// import java.util.Scanner;

// public class EvenOddMain {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter a number: ");
//         int num = sc.nextInt();

//         if (num % 2 == 0) {
//             System.out.println(num + " is Even");
//         } else {
//             System.out.println(num + " is Odd");
//         }
//         sc.close();
//     }
// }

// import java.util.Scanner;

// public class ArraySum {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter array size: ");
//         int n = sc.nextInt();

//         int[] arr = new int[n];
//         int sum = 0;

//         System.out.println("Enter " + n + " elements:");
//         for (int i = 0; i < n; i++) {
//             arr[i] = sc.nextInt();
//             sum += arr[i];
//         }

//         System.out.println("Sum of array elements = " + sum);
//         sc.close();
//     }
// }


// 

import java.util.Scanner;

public class SwapWithoutThird {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number (a): ");
        int a = sc.nextInt();
        System.out.print("Enter second number (b): ");
        int b = sc.nextInt();

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("After swapping: a = " + a + ", b = " + b);
        sc.close();
    }
}
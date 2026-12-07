//Print the name n times using recursion

import java.util.Scanner;

public class number {
    public static void printName(int i, int n) {
        if (i > n) {
            return;
        }
        System.out.println("India");
        printName(i +1, n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of times n: ");
        int n = sc.nextInt();
        printName(1, n);
        sc.close();
    }
}

package String;

import java.util.Scanner;

public class traversal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the String for Traversal: ");
        String name  = sc.next();
        for(int i = 0;i< name.length();i++){
            System.out.println(name.charAt(i));
        }
        sc.close();
    }
}

package String;
import java.util.Scanner;
public class concatination {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the String s1:");
        String s1= sc.next();

        System.out.print("Enter the String s2:");
        String s2 = sc.next();
        System.out.println("Concatination: "+ s1+" "+ s2);

        //length Function ...
        System.out.println(s1.length()); 


        sc.close();
    }
}

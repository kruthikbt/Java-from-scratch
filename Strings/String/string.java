package String;
import java.util.*;
public class string {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        //String Declaration
        // String name  = "Thanos";
        // String fullName = "Tony Stark";
        // String sentence = "My name is Tony Stark";

        System.out.println("Enter the name of the String: ");
        String newName = sc.next();  //Only for input of first word.

        System.out.println("Enter the Sentence : ");
         String sentence = sc.nextLine();// for complete sentence input.

        System.out.println("The newName is : "+ newName);
        System.out.println("The sentence  is : "+ sentence );
        sc.close();

    }

}

package Arrays;
import java.util.*;
public class Searching {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int array[] = new int[4];

        System.out.println("Enter the 4 Array Elements: ");
        for(int i=0;i<4;i++){
            array[i]= sc.nextInt();
        }

        for(int i=0;i<4 ;i++){
            if( array[i] == 45){
                System.out.print("The Element 45 is found at index  "+i);
            }
        }

        sc.close();
    }
}

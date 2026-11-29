package DArrays;
import java.util.*;
public class program1 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.print("Enter the Number of rows:");
        int rows = sc.nextInt();

        System.out.print("Enter the Number of Columns: ");
        int cols = sc.nextInt();

        int twoDArray[][] = new int[rows][cols];

        System.out.println("Enter the matrix Elements: ");
        for(int i=0;i< rows;i++){
            for(int j=0;j<cols;j++){
                twoDArray[i][j]= sc.nextInt();
            }
        }

        System.out.println("The matrix Elemensts are: ");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                System.out.print(twoDArray[i][j]+ " ");
            }
            System.out.println();
        }
        sc.close();
     }
}

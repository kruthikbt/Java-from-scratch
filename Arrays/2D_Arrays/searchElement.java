package DArrays;
import java.util.*;
public class searchElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int rows = sc.nextInt();

        System.out.println("Enter the number of Columns : ");
        int cols = sc.nextInt();

        int searchElement[][]= new int[rows][cols];
        System.out.println("Enter the Matrix Elments: ");
        for(int i=0;i<rows;i++){
            for(int j=0;j<rows;j++){
                searchElement[i][j]= sc.nextInt();
            }
        }


        System.out.println("The Matrix Elments are: ");
        for(int i=0;i<rows;i++){
            for(int j=0;j<rows;j++){
                System.out.print(searchElement[i][i]+ " ");
            }
            System.out.println();
        }


        System.out.println("Enter the Value of x to be Searched: ");
        int x = sc.nextInt();
        for(int i=0;i<rows;i++){
            for(int j=0;j<rows;j++){
                if( searchElement[i][j] == x){
                    System.out.println("The Element is found at : "+ "["+i +","+ j + "]");
                }
            }
        }





        sc.close();
    }
}
import java.util.Scanner;
public class even {

public static void printEven(int i,int n){
    
    if(i> n){
        return;
    }
    for(i = 1;i<n;i++){
        if(i%2 == 0)
        System.out.println(i);
    }
    printEven(i+1, n);
}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n =sc.nextInt();
        printEven(1, n);
       sc.close();
    }
     
}

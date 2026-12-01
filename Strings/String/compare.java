package String;

public class compare {
    public static void main(String[] args) {
        String A = "Microsoft";//larger string
        String B = "Google";// smaller string.
        
        int compare = A.compareTo(B); // returns +ve integer.
        System.out.println(compare);

        int compare1= B.compareTo(A);  // returns -ve integer.
        System.out.println(compare1);

        int compare3= B.compareTo(B);  
        System.out.println(compare3); //returns 0 as both are same string.

        int compare4= A.compareTo(A);  
        System.out.println(compare4); // returns 0.

        if(A.compareTo(B)> 0){
            System.out.println("A is lexiologically Greater than B");
        }
        else{
            System.out.println("B is lexiologically Greater than A");
        }
    }
}

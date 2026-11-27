//Find the Maximum and Minimum values in the given array

package Arrays;
public class Max_Min {
    public static void main(String[] args) {
        int array[]= {10,20,30,40,50};

        int max= Integer.MIN_VALUE;
        int min= Integer.MAX_VALUE;

        for(int i=0;i<5;i++){
            if(array[i]> max){
                max = array[i];
            }
            if(array[i] < min){
                min = array[i];
            }
        }

        System.out.println("The maximium value is :"+max);
        System.out.println("The manimium value is :"+min);


    }
}

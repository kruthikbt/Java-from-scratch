package Arrays;

public class My_Program {
    public static void main(String[] args) {
        int array[]= {10,20,30,40,50};

        int max= array[0];
        int min= array[0];

        for(int i=0;i<5;i++){
            if(array[i]> array[0]){
                max = array[i];
            }
            if(array[i] < array[0]){
                min = array[i];
            }
        }

        System.out.println("The maximium value is :"+max);
        System.out.println("The manimium value is :"+min);


    }
    

    }


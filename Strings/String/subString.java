package String;

public class subString {
    public static void main(String[] args) {
        String name = "Sam Altman";
        String newName = name.substring(0,0); //Empty String
        System.out.println(newName);

        String name1= "Mark Zukerberg";
        String newName1 = name1.substring(0);
        System.out.println(newName1);

        String name2 = "Elon Mask";
        String newName2 = name2.substring(5,9); //Empty String
        System.out.println(newName2);
    }
}

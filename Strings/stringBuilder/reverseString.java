package String.stringBuilder;

public class reverseString {
    public static void main(String[] args) {
        StringBuilder s = new StringBuilder("hello");
        for(int i=0;i<s.length()/2; i++){
            int front =i; //stores index
            int last = s.length() - 1 -i; //stores  index.

            char frontChar = s.charAt(front); // stores the character.
            char backChar = s.charAt(last);

            s.setCharAt(front, backChar);
            s.setCharAt(last, frontChar);
        }
        System.out.println(s);
    }
}

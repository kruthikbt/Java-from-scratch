package String.stringBuilder;

public class builder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Antony");
        System.out.println(sb);

        //Character at 0
        System.out.println(sb.charAt(4));

        //set character
        sb.setCharAt(0,'P' );
        System.out.println(sb);

        //insert method - Just adds the given string 
        sb.insert(0, 'H');
        System.out.println(sb);
        sb.insert(5, 'n');
        System.out.println(sb);

        //delete  extra n added
        sb.delete(5, 6);  //6 is non inclusive.
        System.out.println(sb);
        //removing the substring Ant
        sb.delete(0, 3);
        System.out.println(sb);

        //append - add at the end
        sb.append(" singh");
        System.out.println(sb);

        //length of the string.
        System.out.println(sb.length());
    }
}

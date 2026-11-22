package StringBuilder;

public class SB {
    public static void main(String args[]){
        StringBuilder sb = new StringBuilder("Tony Stark");
         System.out.println(sb);

        // System.out.println(sb.charAt(0));

        // sb.setCharAt(0, 'P');
        // System.out.println(sb);

        sb.insert(2, 'n');
        System.out.println(sb);

        //delete the extra 'n'

        sb.delete(2, 4);
        System.out.println(sb);
    }
}

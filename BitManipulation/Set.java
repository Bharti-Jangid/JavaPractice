package BitManipulation;

public class Set {
    public static void main(String args[]){
        int n = 5;
        int pos = 1;
        int bitMark = 1<<pos;

        int NewNumber = bitMark | n;
        System.out.print(NewNumber);
    }
}

package BitManipulation;

public class Clear {
    public static void main(String args[]){
        int n = 5;
        int pos = 2;
        int bitMark = 1<<pos;
        int notBitMark = ~(bitMark);

        int newNumber = notBitMark & n;
        System.out.print(newNumber);

    }
}

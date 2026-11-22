package BitManipulation;

public class Get {
    public static void main(String args[]){
        int n = 5;
        int pos = 3;
        int bitMark = 1<<pos;

        if((bitMark & n) == 0){
            System.out.print("bit was zero");
        } else {
            System.out.print("bit was one");
        }


    }
}

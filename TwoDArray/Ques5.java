package TwoDArray;

public class Ques5 {
    public static void main(String args[]){
        int arr [][] = {
            {1,3,5},
            {7,9,8}
        };

        for(int i=0; i<arr.length; i++){
            
            int sum = 0;

            for(int j=0; j<arr.length; j++){
                sum = sum + arr[i][j];
            }

            System.out.print("row" + (i+1) + "sum =" + sum);
        }
    }
}

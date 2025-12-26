import java.lang.reflect.Array;
import java.util.Arrays;

public class Targil5 {
    public static void main(String[] args){
        int[] numbers =  {1,3,6,11,10,9,4,2,0};
        System.out.print(CheckArray(numbers));
    }

    // O(n) - סיבוכיות
    public static int CheckArray(int[] numbers){

        int maxNumber = numbers[0];
        int maxIndex = 0;
        for(int i = 0; i < numbers.length; i++){
            if (numbers[i] > maxNumber){
                maxNumber = numbers[i];
                maxIndex = i ;
            }
        }

        boolean up = false;
        int countUp = 0;
        for(int j = 0; j <= maxIndex; j++) {
            if (numbers[j] < numbers[j+1]) {
                countUp++;
            }
        }
        if (countUp == maxIndex){
            up = true;
        }

        boolean down = false;
        int countDown = 0;
        for(int j = maxIndex; j < numbers.length -1 ; j++) {
            if (numbers[j] > numbers[j+1]) {
                countDown++;
            }
        }
        int partDown =  numbers.length - maxIndex -1;
        if (countDown == partDown){
            down = true;
        }

        if (up == true && down == true){
            return maxIndex;
        }

        return -1;
    }


}

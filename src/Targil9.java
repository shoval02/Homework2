import java.util.Arrays;

public class Targil9 {
    public static void main(String[] args){
        int[] ArrayOriginal = {54,52,87,1,83,76,12,76,12,98,12,6};
        System.out.print(Arrays.toString(countArray(ArrayOriginal, 50)));

    }
    // O(n) - סיבוכיות
    public static int[] countArray( int[] array, int number){
        int [] newArray = new  int[3];
        int countSmall = 0;
        int countBig = 0;
        int countNumber = 0;
        for (int i = 0; i < array.length; i++){
            if (array[i] < number){
                countSmall++;
                newArray[0] = countSmall;
            }if (array[i] == number) {
                countNumber++;
                newArray[1] = countNumber;

            }else if (array[i] > number){
                countBig++;
                newArray[2] = countBig;

            }

        }
        return newArray;

    }
}

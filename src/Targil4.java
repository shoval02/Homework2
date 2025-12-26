import java.util.Arrays;

public class Targil4 {
    public static  void main(String[] args){
        int[] array = {2, 7, 4, 9, 10};
        System.out.println(Arrays.toString(returnBooleanArray(array)));


    }
    // O(n) - סיבוכיות

    public static boolean[] returnBooleanArray(int[] array) {
        boolean[] array3 = new boolean[array.length];
        boolean evenNumber = false;
        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) {
                evenNumber = true;
                array3[i] = evenNumber;
            }

        }return array3;


    }

}

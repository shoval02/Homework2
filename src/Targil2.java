import java.sql.Array;
import java.util.Arrays;
import java.util.Scanner;

public class Targil2 {
    public static void main(String[] args) {
        int[] array1 = {1, 8, 9};
        int[] array = {7, 9, 6, 3};
       // System.out.println(Arrays.toString(newArray(array1, array)));
       int[] Array1 = newArray(array1, array);
       for(int i = 0; i < Array1.length; i++){
           System.out.print( Array1[i] + " ," );
       }

    }
    // O(n) - סיבוכיות
    public static int[] newArray(int[] array1, int[] array2) {
        int[] array3 = new int[array1.length + array2.length];
        for(int i = 0; i < array1.length; i++) {
            array3[i] = array1[i];
        }
        for(int i = 0; i < array2.length; i++){
          array3[array1.length + i] = array2[i];
        }
        return array3;
    }

}

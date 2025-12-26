import java.sql.Array;
import java.util.Arrays;

public class Targil3 {
    public static void main(String[] args) {
        int[] array = {1, 4, 7, 1, 8, 9, 2, 1, 3, 8, 0};

        int[] arr = newArray(array);
        for (int i =0; i < arr.length;i++){
            System.out.print(arr[i] + " ,");
        }

       // System.out.println((Arrays.toString(newArray(array))));

    }
    // O(n^2) - סיבוכיות

    public static int[] newArray(int[] array) {
        int[] newArray = new int[array.length];
        int number = 0;

        for (int i = 0; i < array.length; i++) {
            int count = array[i];
            boolean isEmpty = false;
            for (int j = 0; j < number; j++) {
                if (count == newArray[j]) {
                    isEmpty = true;
                    break;
                }
            }
            if (isEmpty == false) {
                newArray[number] = count;
                number++;
            }
        }
        int[] newArray2 = new int[number];
        for (int x = 0; x < number; x++) {
            newArray2[x] = newArray[x];
        }
        return newArray2;

            }

        }




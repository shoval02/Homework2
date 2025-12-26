import java.util.Arrays;

public class Targil7 {
    public static void main(String[] args){
        int[] newArrayX3 = { 1, 2, 4, 3, 6, 8, 3};
        System.out.print(Arrays.toString(newArrayX3(newArrayX3)));

    }
    // O(n) - סיבוכיות
    public static int[] newArrayX3 (int[] Array){
        int num = 3;
        int[] newArrayX3 = new int[Array.length];
        for (int i = 0; i < Array.length; i++){
            if (i % 2 == 1){
                Array[i] *= num;
            }
        }
        return Array;
    }
}

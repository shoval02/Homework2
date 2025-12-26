import java.util.Scanner;

public class Targil1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] array = {7, 6, 9, 3};
        int number = 3;
        System.out.println(toCechNumber(array, number));

    }

    // O(n) - סיבוכיות
    public static boolean toCechNumber(int[] array, int number) {
        boolean answer = false;
        for (int i = 0; i < array.length; i++) {
            if (array[i] > number) {
                answer = true;
            }
        }
        return answer;
    }
}

import java.util.Scanner;

public class Targil15 {
    public static void main(String[] args) {
        printNumberBig();
        }

    // O(1) - סיבוכיות
    public static void printNumberBig(){
        Scanner scanner = new Scanner(System.in);

        double[] number = new double[10];
        System.out.println("write 10 numbers");
        for (int i = 0; i < 10; i++) {
            number[i] = scanner.nextDouble();
        }

        double sum = 0;
        for (int j = 0; j < number.length; j++) {
            sum += number[j];
        }

        double average = sum / 10;
        System.out.println("average: " + average);

        double[] bigNumber = {};
        for (int x = 0; x < number.length; x++) {
            if (number[x] > average) {
                System.out.print(number[x] + ", ");
            }
        }

    }
}



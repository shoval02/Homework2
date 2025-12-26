public class Targil6 {
    public static void main(String[] args){
        int[] Array = {1, 5, 9, 5, 4, 3, 9, 1, 9 };
        System.out.print(numberInArray(Array, 1));


    }
    // O(n) - סיבוכיות
    public static int numberInArray(int[] Array , int number){
        int count = 0;
        for(int i = 0; i < Array.length; i++){
            if (Array[i] == number){
                count++;
            }
        }
        return count;

    }
}

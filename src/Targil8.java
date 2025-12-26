public class Targil8 {
    public static void main(String[] args){
        int[] Array1 = {3,6,1,8,0,1,5,1,2,2,25};
        System.out.print(sumNumber(Array1, 12));

    }
    // O(n) - סיבוכיות
    public static int sumNumber(int[] array, int number){
        int sum = 0 ;
        for (int i = 0; i < array.length; i++){
            sum += array[i];
            if (sum > number){
                return i;
            }
        }
        return -1;
    }
}

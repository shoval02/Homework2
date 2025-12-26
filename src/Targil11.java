public class Targil11 {
    public static void main(String[] args){
        String[] ArrayStr = {"shoval", "or", "shira"};
        char char1 = 'a';
        System.out.print(countChar(ArrayStr ,char1));

    }
    // O(n^2) - סיבוכיות
    public static int countChar(String[] ArrayStr , char char1){
        int count = 0;
        for (int i = 0; i < ArrayStr.length; i++){
            String oneStr = ArrayStr[i];
            for (int j = 0; j < oneStr.length(); j++){
                if (oneStr.charAt(j) == char1){
                    count++;
                }
            }
        }
        return count;
    }
}

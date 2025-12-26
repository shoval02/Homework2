public class Targil19 {
    public static void main(String[] args){
        String str1 = "food";
        String str2 = "dog";
        char charOne = 'o';
        System.out.println(checkCharInStr(str1,str2,charOne));
    }
    // O(n) - סיבוכיות
    public static String checkCharInStr (String str1, String str2 , char charOne){
        String strMaxChar = str1;
        int countStr1 = 0;
        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) == charOne) {
                countStr1++;
            }
        }
        int countStr2 = 0;
        for (int i = 0; i < str2.length(); i++) {
            if (str2.charAt(i) == charOne) {
                countStr2++;
            }
        }

        if (countStr2 > countStr1){
            strMaxChar = str2;
        }else if (countStr2 == countStr1){
            strMaxChar = str1 + str2;

        }
        return strMaxChar;

    }
}

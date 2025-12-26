public class Targil13 {

    public static void main(String[] args){
        String str = "hello";
        System.out.println(reverseStr(str));

    }
    // O(n) - סיבוכיות
    public static String reverseStr(String str){
        String newStr = " ";
        for (int i = str.length()-1; i >= 0; i--){
            newStr += str.charAt(i);

        }

        return newStr;
    }

}

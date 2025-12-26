import java.util.Arrays;

public class Targil14 {
    public static void main(String[] args) {
        String str = "abc";
        String str1 = "12345";
        System.out.print(getCombinedString(str, str1));
    }
    // O(n) - סיבוכיות
    public static String getCombinedString(String str, String str1) {
        String newString = " ";

        for (int i = 0; i < str.length(); i++) {
            newString += str.charAt(i);
            newString += str1.charAt(i);
        }

        for (int x = str.length(); x < str1.length(); x++) {
            newString += str1.charAt(x);

        }
        return newString;
    }
}


public class Targil16 {
    public static void main(String[] args) {
        String str = "abbcc";
        System.out.println(twoChar(str));
    }
    // O(n^2) - סיבוכיות
    public static char twoChar(String str) {
        char twoChar = ' ';

        for (int i = 0; i < str.length(); i++) {
            char checkChar = str.charAt(i);
            for (int j = 0; j < i; j++){
                if (str.charAt(j) == checkChar) {
                    twoChar = checkChar;
                    return twoChar;
                }
            }
        }
        return twoChar;
    }
}

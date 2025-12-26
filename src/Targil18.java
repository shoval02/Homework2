public class Targil18 {
    public static void main(String[] args) {
        String[] str = {"lion", "hipopotam","dog", "rabbit"};
        System.out.println(minStr(str));

    }
    // O(n) - סיבוכיות
    public static int minStr(String[] str) {
        String min = str[0];
        int minIndex = 0;
        for (int i = 0; i < str.length; i++) {
            if (str[i].length() < min.length( )) {
                min = str[i];
                minIndex = i;
            }
        }
        return minIndex;
    }

}

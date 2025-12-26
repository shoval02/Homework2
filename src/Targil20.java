public class Targil20 {
    public static void main(String[] args) {
        String str = "yya bcccdddd";
        System.out.println(minChar(str));

    }
    // O(n^2) - סיבוכיות
    public static char minChar(String str) {
        int minCount = str.length();
        char min = str.charAt(0);

        for (int i = 0; i < str.length(); i++) {
            char check = str.charAt(i);
            int count = 0;

            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(j) == check){
                    count++;
                }
            }

            if (count < minCount){
                minCount = count;
                min = check;
            }
        }
        return min;
    }

}



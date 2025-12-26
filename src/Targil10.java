public class Targil10 {
    public static void main(String[] args){
        String str1 = "shoval";
        String str2 = "shaul";
        System.out.print(checkCharInStrings(str1, str2));

    }
    // O(n) - סיבוכיות
    public static boolean checkCharInStrings(String str1, String str2){
        char firstStr1 = str1.charAt(0);
        char firstStr2 = str2.charAt(0);
        boolean answer = false;
        int lastIndex1 = 0;
        int lastIndex2 = 0;

        for (int i = 0; i < str1.length(); i++){
            lastIndex1++;
        }
        int IndexStr1 = lastIndex1 - 1;

        for (int j = 0; j < str2.length(); j++){
            lastIndex2++;
        }
        int IndexStr2 = lastIndex2 - 1;

        char S1 = str1.charAt(IndexStr1);
        char S2 = str2.charAt(IndexStr2);
        if (firstStr1 == firstStr2 && S1 == S2){
            answer = true;
        }
        return answer;
        }
    }


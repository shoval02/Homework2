public class Tirgol {
    public static void main(String[] args){

    }
    // O(n^2) - סיבוכיות
    public static String[] newArray(String[] strArr, char charStr){
       int countChar = 0; // כמות פעמים שהתו קיים במחרוזת
        int countSize = 0; // גודל המערך החדש

        //לולאה שעוברת על המערך
        for (int i = 0; i < strArr.length; i++) {
            for (int j = 0; j < strArr[i].length(); j++) { //רצה על כל תו במחרוזת במיקום ה-i
                String str = strArr[i];
                if (str.charAt(i) == charStr) {
                    countChar++;
                }
            }
            if (countChar <= 2) {
                countSize++;
            }
        }
        String[] newArr = new String[countSize];
        int newIndex = 0;

return strArr;
    }
}

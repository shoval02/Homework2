import java.util.Arrays;

public class Targil21 {
    public static void main(String[] args) {
        String password = "shova%l123";
        System.out.print(checkStrongPassword(password));
    }
    // O(n) - סיבוכיות
    public static boolean checkStrongPassword(String password) {
        int lenPass = password.length(); //אורך המחרוזת
        System.out.println("len:" + lenPass);

        int isContains = 0; //בדיקה אם הוא מכיל תו מסוים אם כן זה יהפוך ל-1
        String chars = "!&%$";
        for (int i = 0; i < chars.length(); i++) {
            for (int j = 0; j < password.length(); j++) {
                if (chars.charAt(i) == password.charAt(j)) {
                    isContains++;
                }
            }
        }

        System.out.println("isContains:" + isContains);

        String number = "1234567890";
        int count = 0;
        for (int i = 0; i < number.length(); i++) {
            for (int j = 0; j < password.length(); j++) {
                if (number.charAt(i) == password.charAt(j)) {
                    count++;
                }
            }
        }
        System.out.println("count:" + count);

        boolean strongPassword = false;
        if (lenPass >= 9 && isContains == 1 && count >= 2) {
            strongPassword = true;
        } else {
            strongPassword = false;
        }


        return strongPassword;
    }

    }



import java.util.Arrays;

public class Targil17 {

    public static void main(String[] args){
        String[] str = { "apple" , "banana" };
        System.out.println(Arrays.toString(changeChar(str)));

    }
    // O(n) - סיבוכיות
    public static String[] changeChar(String[] str){
       for (int i =0; i < str.length; i++){
           str[i]= str[i].replace("a","c");


       }
       return str;
    }
}

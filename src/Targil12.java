public class Targil12 {

    public static void main(String[] args) {
        String[] words = {"dappley", "banana", "apple", "orange", "apple"};
        String target = "apple";
        System.out.print(SearchStr(words, target));

    }
    // O(n) - סיבוכיות
    public static int SearchStr(String[] arr, String target) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                count++;
            }else if (arr[i].contains(target)){
                count++;
            }
        }
        return count;
    }
}


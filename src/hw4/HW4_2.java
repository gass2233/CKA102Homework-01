package hw4;
//請建立一個字串,經過程式執行後,輸入結果是反過來的
//例如String s = “Hello World”,執行結果即為dlroW olleH
//(提示:String方法,陣列)
public class HW4_2 {
    public static void main(String[] args) {
        String s = "Hello World";
        int len = s.length();
        char[] arr = s.toCharArray();
        char[] result = new char[len];

        for (int i = 0; i < arr.length; i++) {
            result[i] = arr[len - 1 - i];
        }

        System.out.println(result);
    }
}


package hw4;
//請設計由鍵盤輸入三個整數,分別代表西元yyyy年,mm月,dd日,執行後會顯示是該年的第幾天
//
//例:輸入 1984 9 8 三個號碼後,程式會顯示「輸入的日期為該年第252天」
//
//(提示1:Scanner,陣列)
//(提示2:需將閏年條件加入)
//(提示3:擋下錯誤輸入:例如月份輸入為2,則日期不該超過29)
import java.util.Scanner;
public class HW4_5 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("請輸入西元年 月 日(以空白分隔):");
        int yyyy = sc.nextInt();
        int mm = sc.nextInt();
        int dd = sc.nextInt();

        // 每月天數陣列(索引 0 不用,1~12 對應月份)
        int[] days = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        // 閏年判斷:4 的倍數且不是 100 的倍數,或是 400 的倍數
        boolean isLeap = (yyyy % 4 == 0 && yyyy % 100 != 0) || (yyyy % 400 == 0);
        if (isLeap) {
            days[2] = 29;
        }

        // 擋下錯誤輸入
        if (mm < 1 || mm > 12) {
            System.out.println("輸入錯誤:月份必須介於 1 ~ 12");
        } else if (dd < 1 || dd > days[mm]) {
            System.out.println("輸入錯誤:" + yyyy + " 年 " + mm + " 月只有 " + days[mm] + " 天");
        } else {
            int total = 0;
            for (int i = 1; i < mm; i++) {   // 加總前面幾個月的天數
                total += days[i];
            }
            total += dd;                      // 再加上當月的日數
            System.out.println("輸入的日期為該年第" + total + "天");
        }

        sc.close();
    }
}


package hw3;
//阿文很喜歡簽大樂透(1~49),但他是個善變的人,上次討厭數字是4,但這次他想要依心情決定討
//厭哪個數字,請您設計一隻程式,讓阿文可以輸入他不想要的數字(1~9),畫面會顯示他可以選擇
//的號碼與總數,如圖:
//(提示:Scanner)
//(進階挑戰:輸入不要的數字後,直接亂數印出6個號碼且不得重複)
import java.util.Scanner;
public class HW3_3 {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("請輸入阿文不想要的數字(1~9):");
	        int hate = sc.nextInt();

	        System.out.println("阿文可以選擇的數字有:");
	        int count = 0;

	        for (int x = 1; x <= 49; x++) {
	            // 個位數是討厭的數字,或十位數是討厭的數字,就跳過
	            if (x % 10 == hate || x / 10 == hate) {
	                continue;
	            }
	            System.out.printf("%d ", x);
	            count++;
	        }

	        System.out.println();
	        System.out.println("可用數字總數為:" + count);

	        sc.close();
	    }
	}



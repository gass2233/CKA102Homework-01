package hw3;
//請設計一隻程式,使用者輸入三個數字後,輸出結果會為正三角形、等腰
//三角形、其它三角形或不是三角形,如圖示結果:
//(提示:Scanner,三角形成立條件,判斷式if else)
//(進階功能:加入直角三角形的判斷)
import java.util.Scanner;

public class HW3_1 {
	public static void main(String[] args) {
//		int i ;//宣告一個int變數
//		double d;//宣告一個double變數
		Scanner	sc = new Scanner(System.in);
		System.out.println("請輸入:");
		double a =sc.nextDouble();
		double b =sc.nextDouble();
		double c =sc.nextDouble();
		if(a + b > c && a + c > b && c + b > a){
			if(a == b && b == c) {
				System.out.println("正三角形");
			}else if (a == b || b == c || a ==c ) {
					System.out.println("等腰三角形");
				}else {
					System.out.println("其他三角形");	
				}
		}else {
					System.out.println("不是三角形");
				}
		sc.close();
			}
			
		}

//if(sc.hasNextInt()) {
//系統判斷鍵盤輸入是否int整數,結果為布林值
//i = sc.nextInt();
//}
package hw5;
//請設計一個方法為starSquare(int width, int height),當使用者鍵盤輸入寬與高時,即會印出對應的*長方形,如
//圖:
import java.util.Scanner;
public class HW5_1 {
	public static void starSquare(int width, int height) {
        for (int i = 0; i < height; i++) {        // 外層:控制列數(高)
            for (int j = 0; j < width; j++) {     // 內層:控制每列的 * 數(寬)
                System.out.print("*");
            }
            System.out.println();                  // 一列印完換行
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("請輸入寬:");
        int width = sc.nextInt();
        System.out.print("請輸入高:");
        int height = sc.nextInt();

        starSquare(width, height);

        sc.close();
    }
}


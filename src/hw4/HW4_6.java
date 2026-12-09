package hw4;
//班上有8位同學,他們進行了6次考試結果如下:
//	請算出每位同學考最高分的次數
//	(提示:二維陣列)
public class HW4_6 {
	 public static void main(String[] args) {
	        // 二維陣列:scores[同學][考試次數],8 位同學、6 次考試(範例資料,請換成題目的數字)
	        int[][] scores = {
	            {10, 37, 100, 77, 98, 90},   // 同學 1
	            {35, 75, 70, 95, 70, 80},   // 同學 2
	            {40, 77, 79, 70, 89, 100},   // 同學 3
	            {100, 89, 90, 89, 90, 75},   // 同學 4
	            {90, 64, 75, 60, 75, 50},   // 同學 5
	            {85, 75, 70, 75, 90, 20},   // 同學 6
	            {75, 70, 79, 85, 89, 99},   // 同學 7
	            {70, 95, 90, 89, 90, 75}    // 同學 8
	        };

	        int students = scores.length;      // 8
	        int exams = scores[0].length;      // 6
	        int[] topCount = new int[students]; // 每位同學考最高分的次數

	        // 逐次考試(逐欄)處理
	        for (int j = 0; j < exams; j++) {
	            // 1. 找出這次考試的最高分
	            int max = scores[0][j];
	            for (int i = 1; i < students; i++) {
	                if (scores[i][j] > max) {
	                    max = scores[i][j];
	                }
	            }
	            // 2. 分數等於最高分的同學,次數 +1
	            for (int i = 0; i < students; i++) {
	                if (scores[i][j] == max) {
	                    topCount[i]++;
	                }
	            }
	        }

	        // 輸出結果
	        for (int i = 0; i < students; i++) {
	            System.out.println("第 " + (i + 1) + " 位同學考最高分的次數:" + topCount[i]);
	        }
	    }
	}


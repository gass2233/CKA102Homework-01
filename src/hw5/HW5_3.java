package hw5;
//利用Overloading,設計兩個方法int maxElement(int x[][])與double maxElement(double x[][]),
//可以找出二維陣列的最大值並回傳,如圖:
public class HW5_3 {

	    public static int maxElement(int x[][]) {
	        int max = x[0][0];
	        for (int i = 0; i < x.length; i++) {
	            for (int j = 0; j < x[i].length; j++) {
	                if (x[i][j] > max) {
	                    max = x[i][j];
	                }
	            }
	        }
	        return max;
	    }

	    public static double maxElement(double x[][]) {
	        double max = x[0][0];
	        for (int i = 0; i < x.length; i++) {
	            for (int j = 0; j < x[i].length; j++) {
	                if (x[i][j] > max) {
	                    max = x[i][j];
	                }
	            }
	        }
	        return max;
	    }

	    public static void main(String[] args) {
	        int a[][] = {{1, 6, 3}, {9, 5, 2}};
	        double b[][] = {{1.2, 3.5, 2.2}, {7.4, 2.1, 8.2}};

	        System.out.println("int 陣列最大值：" + maxElement(a));
	        System.out.println("double 陣列最大值：" + maxElement(b));
	    }
	}



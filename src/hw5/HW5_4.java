package hw5; //5-4
//請設計一個類別MyRectangle:
//(1) 有兩個double型態的屬性為width, depth
//(2) 有三個方法:
//
//void setWidth(double width): 將收到的引數指定給width屬性
//void setDepth(double depth): 將收到的引數指定給depth屬性
//double getArea(): 能計算該長方形的面積
//
//(3) 有兩個建構子:
//
//public MyRectangle(): 不帶參數也無內容的建構子
//public MyRectangle(double width, double depth): 傳入的兩個引數會指定給對應的屬性
 class MyRectangle {
	private double width;
	private double depth;
	
	MyRectangle(double width ,double depth){
		this.width = width;
		this.depth = depth;
	}
	
	MyRectangle(){}
	
	void setWidth(double width) {
		this.width = width;
	}
	
	void setDepth(double depth) {
		this.depth = depth;
	}
	
	double getArea()
	{
		return width * depth;
	}
}
 	public class HW5_4{
 		public static void main(String[] args) {
 			MyRectangle r1 = new MyRectangle(5.0, 10.0);
 			System.out.println("Area:" + r1.getArea());
 			System.out.println("=======================");
 			MyRectangle r2 = new MyRectangle();
 			r2.setWidth(7.0);
 			r2.setDepth(3.0);
 			System.out.println("Area:" + r2.getArea());
 		}
 	}

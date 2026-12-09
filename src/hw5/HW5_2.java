package hw5;

//請設計一個方法為randAvg(),
//從10個 0~100(含100)的整數亂數中取平均值並印出這10個亂數與平均值:
public class HW5_2 {

	public static void randAvg() {
		int sum = 0;
		System.out.print("10個亂數：");
		for (int i = 0; i < 10; i++) {
			int n = (int) (Math.random() * 101); // 0~100
			System.out.print(n + " ");
			sum += n;
		}
		double avg = sum / 10.0;
		System.out.println("\n平均值：" + avg);
	}

	public static void main(String[] args) {
		randAvg();
	}
}
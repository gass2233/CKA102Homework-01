package hw2;

public class HW2_4 {
	public static void main(String[] args) {
		System.out.println("阿文可以選擇的數字有:");
		int count = 0;
	for(int x = 1; x <= 49; x++) {
		if (x % 10 == 4 || x / 10 == 4) {
			continue;
	}
		System.out.printf("%d" ,x);
		count++;
	}
		System.out.println("");
		System.out.println("可用數字總數為:"+count);
	
	}	
}

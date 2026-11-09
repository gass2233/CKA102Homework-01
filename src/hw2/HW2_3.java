package hw2;

public class HW2_3 {
	public static void main(String[] agrs) {
		int sum = 1;
		int count = 1;
		while ( count <= 9) {
			count++;
			
            sum *= count;  
		}
		System.out.println(sum);
	}
}

package hw1;

public class HW1_5 {
	public static void main(String[] args) {
		int PV = 1500000;
		double result = Math.pow(1.02,10);
		double FV = PV * result;
		System.out.println("FV = " + FV);
		System.out.printf("FV =%.3f", FV);
	}

}

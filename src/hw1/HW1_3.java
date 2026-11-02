package hw1;

public class HW1_3 {
	public static void main(String[] args) {
		int num1 = 2556559 ,Day = 60 * 60 * 24,
				hour = 60 * 60,min = 1 * 60 ,sc = 1;
		int howday = num1 / Day;
		int howhour = (num1 - (howday * Day)) / hour;
		int howmin = (num1 - (howday * Day)-(howhour *hour)) / min;
		int howsc = (num1 - (howday * Day)-(howhour *hour)-(howmin*min)) / sc ; 
		System.out.println(howday);
		System.out.println(howhour);
		System.out.println(howmin);
		System.out.println(howsc);
	}

}

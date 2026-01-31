package javaPro;

public class Arithematic {
	public static void main(String[] args) {
		try {
			int a=10;
			int b=0;
			int c=a/b;
		}
		catch(ArithmeticException ae) {
			System.out.println(ae);
		}
	}
}

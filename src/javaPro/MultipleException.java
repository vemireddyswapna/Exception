package javaPro;

public class MultipleException {
public static void main(String[] args) {
	try {
	int result=10/0;
	int[] number= {1,2,3};
	System.out.println(number[5]);
	}
	catch(ArithmeticException ae) {
		System.out.println(ae);
	}
	catch(ArrayIndexOutOfBoundsException ae1) {
		System.out.println(ae1);
	}
}
}

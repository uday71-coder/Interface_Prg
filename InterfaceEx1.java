package interfacepack;

interface Math1 {
	int MAX = 100; // public static & final.

	// abstract methods.
	void sum(int x, int y);

	int square(int n);

	// static method
	static void cube(int n) {
		System.out.println("Cube = " + (n * n * n));
	}

	// default method.
	default void mult(int x, int y) {
		System.out.println("Multiplication = " + (x * y));
	}
}

class MyMath1 implements Math1 {

	@Override
	public void sum(int x, int y) {
		System.out.println("Sum = " + (x + y));
	}

	@Override
	public int square(int n) {
		// TODO Auto-generated method stub
		return n * n;
	}

}

public class InterfaceEx1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Math1 m = new MyMath1();
		m.sum(253, 156);
		System.out.println("Square = " + m.square(693));
		m.mult(263, 1234);
		Math1.cube(69); // static method should be called using Interface name.

	}

}

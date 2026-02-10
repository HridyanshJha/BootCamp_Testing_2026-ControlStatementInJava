package LoopControlStatement;

public class Simple_For_loop {

	public static void main(String[] args) {
		int sum = 0;
		for(int j = 1; j <= 10; j++) {
			sum += j;
		}
		System.out.println("The sum of fist 10 natural numbers is: " + sum);
	}
}

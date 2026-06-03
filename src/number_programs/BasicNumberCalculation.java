package number_programs;

public class BasicNumberCalculation {

	public static void main(String[] args) {

		int n = 789123;
		System.out.println(n/10);
		System.out.println(n%10);
		int n1 = n/10;
		int n2 = n%10;
		int n3 = n1*10 + n2;
		System.out.println(n3);
	}

}

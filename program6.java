import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number:");
		int num = sc.nextInt();

		int num1 = 0;
		int num2 = 1;
		int num3 = 0;

		for(int i=1; i<=num; i++) {
			System.out.print(num1+" ,");

			num1 = num2 + num3;
			num2 = num3;
			num3 = num1;
		}			
	}
}


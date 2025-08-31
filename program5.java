import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number:");
		int num = sc.nextInt();

		int square = num*num;

		if(square%10==num) {
			System.out.println(num+" Automorphic Number");

		} else {
			System.out.println(num+" Not Automorphic Number");
		}
	}
}

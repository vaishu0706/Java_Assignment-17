import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number:");
		int num = sc.nextInt();

		int temp = num;
		int square = 1;
		int sum = 0;
		while(num>0) {

			int digit = num%10;
			square = digit*digit;
		sum+=square;
		num/=10;
		}		

		if(sum==1) {
			System.out.println(temp+" Happy Number");
		} else {
			System.out.println(temp+" Not Happy Number");
		}
	}
}


import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number:");
		int num = sc.nextInt();
	
		int temp = num;
		int sum = 0;
			while(num>0) {

				int digit = num%10;
				sum+=digit;
			num/=10;
			}

		if(temp%sum==0) {
			System.out.println(temp+" Harshad Number");
		} else {
			System.out.println(temp+" Niven Number");
		}
	}
}


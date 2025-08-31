import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number:");
		int num = sc.nextInt();
		
		int temp = num;
		int sum = 0;
		int i = num;

		while(i>0){
				int fact = 1;
				int digit = i%10;
				while(digit>0){
					fact*=digit;
					digit--;
				}
			sum+=fact;
			i/=10;
		}


		if(num==sum) {
			System.out.println(num+" Strong Number");
		} else {
			System.out.println(num+" Not Strong Number");
		}
	}
}


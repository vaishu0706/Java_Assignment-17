import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number:");
		int num = sc.nextInt();

		int temp = num;
		int flag = 0;
		while(num>0) {
			
			int digit = num%10;
			if(digit == 0){
				flag = 1;
			}
			num/=10;
		}

		if(flag == 1) {
			System.out.println(temp+" Duck Number");
		} else {
			System.out.println(temp+" Not Duck Number");
		}
	}
}


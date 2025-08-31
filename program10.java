import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number:");
		int num = sc.nextInt();

		int val = num;
		int temp = num;
		int count = 0;
		while(num>0){

			int digit = num%10;
			count++;
		num/=10;

		}
			int sum = 0;
			while(temp>0){
				int fact = 1;
				int digit = temp%10;
				for(int i=1; i<=count; i++){

					fact*=digit;
				}
			temp/=10;	
			sum+=fact;
			}

				
		if(val==sum) {
			System.out.println(val+" ArmStrong Number");
		} else {
			System.out.println(val+" Not ArmStrong Number");
		}
	}
}



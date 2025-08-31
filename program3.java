import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number:");
		int num = sc.nextInt();

		int sum = 0;
		for(int i=1; i<num; i++) {
			
			if(num%i==0) {
				sum+=i;
			}
		}

		if(num<sum) {
			System.out.println(num+" Deficient Number");
		} else {
			System.out.println(num+" Not Deficient Number");
		}
	}
}


package basic_programs;

import java.util.Scanner;

/*
 * Date: 9/9/2025
 * Description: Perform arithmetic operations
 */

public class Calculator {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		//Declarations
		int num1, num2;
		
		//Input
		System.out.println("Enter 2 numbers: ");
		num1 = sc.nextInt();
		num2 = sc.nextInt();
		
		//Performing action
		int result = (int) (num1 +  num2);
		
		//Output
		System.out.println("Sum : " + result);
		
		
		
//		System.out.println("Enter data : ");
//		int num1 = sc.nextInt();
//		sc.nextLine();
//		String str = sc.nextLine();
//		int num2 = sc.nextInt();
		
//		System.out.println(num1 + str + num2);
		
		sc.close();
	}

}

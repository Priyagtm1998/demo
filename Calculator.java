package exam;

import java.util.Scanner;

public class Calculator {
	public int arithmetic(int a,char operator,int b)
	{
	   try {
		switch(operator)
		{
		case '+':System.out.println("add="+ (a+b));
		break;
		case '-': System.out.println("Sub="+ (a-b));
		break;
		case '*': System.out.println("multi="+ (a*b));
		break;
		case '/': System.out.println("divi="+ (a/b));
		break;
		}
	   }
	   catch(ArithmeticException e)
	   {
		   System.out.println("exception handled");
	   }
	
	
		return operator;
	}

	public static void main(String[] args) {
	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number");
		int a= sc.nextInt();
		System.out.println("Enter the second number");
		int b=sc.nextInt();
		System.out.println("Enter the operator");
		char operator=sc.next().charAt(0);

		Calculator obj=new Calculator();
		obj.arithmetic(a, operator, b);
		
		

	}

}

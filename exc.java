import java.io.*;
import java.util.*;
public class exc
{
	public static void main(String[] args)
	{
		double a,b;
		double c;
		Scanner sc=new Scanner(System.in);
		try
		{
			System.out.println("enter 2 num");
			a=sc.nextDouble();
			b=sc.nextDouble();
			c=a/b;
			System.out.println("result is"+c);
			
		}
		catch(ArithmeticException e)
		{
			System.out.println("number cannot be divided by 0");
		}
		catch(Exception e)
		{
			System.out.println("an error");
		}
		finally
		{
			System.out.println("end of operation");
		}
		
	}
}

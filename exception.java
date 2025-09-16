import java.io.*;
import java.util.*;
public class exception
{
	public static void main(String[] args) throws ArithmeticException
	{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.println("enter numbers");
			double a=Double.parseDouble(br.readLine());
			double b=Double.parseDouble(br.readLine());
			double c=a/b;
			System.out.println("result is "+c);
		}
		catch(ArithmeticException e)
		{
			System.out.println("cannot divide by 0");
		}
		catch(Exception e)
		{
			System.out.println("error occured");
		}
		finally
		{
			System.out.println("code executed");
		}
	}
}

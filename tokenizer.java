import java.io.*;
import java.util.*;
public class tokenizer
{
	public static void main(String[] args)
	{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		String n;
		String h;
		try
		{
			int sum=0;
			System.out.println("enter integers");
			h=br.readLine();
			StringTokenizer s=new StringTokenizer(h);
			while(s.hasMoreTokens())
			{
				n=s.nextToken();
				System.out.println(n);
				sum=sum+Integer.parseInt(n);
			}
			System.out.println("sum is "+sum);
		}
		catch(Exception e)
		{
			System.out.println("an error");
		}
	}
}

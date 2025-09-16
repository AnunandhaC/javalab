import java.util.*;
//import java.io.*;
public class tok
{
	public static void main(String[] args)
	{
		String str,n;
		int sum=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter");
		str=sc.nextLine();
		StringTokenizer st=new StringTokenizer(str);
		while(st.hasMoreTokens())
		{
			n=st.nextToken();
			System.out.println(n);
			sum=sum+Integer.parseInt(n);
		}
		System.out.println(sum);
	}
}

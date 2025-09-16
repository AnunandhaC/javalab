import java.io.*;
import java.util.*;
class frequency
{
	String s;
	char c;
	int counter()
	{
		int count=0;
		int g=s.length();
		for(int i=0;i<g;i++)
		{
			if(s.charAt(i)==c)
			count++;
		}
		return count;
	}
}

public class fre
{
	public static void main(String[] args)
	{
		frequency f=new frequency();
		//f.s=new char[]{'h','e','l','l','o'};
		//f.c='l';
		//Scanner sc=new Scanner(System.in);
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.println("enter string");
		f.s=br.readLine();
		System.out.println("enter key");
		f.c=(char)br.read();
		int n=f.counter();
		System.out.println(n);
	}
}

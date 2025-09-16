import java.util.*;
public class multithread
{
	public static void main(String[] args)
	{
		randomnum rn=new randomnum();
		rn.start();
	}
}
class odd extends Thread
{
	int n;
	odd(int n)
	{
		this.n=n;
	}
	public void run()
	{
		System.out.println("cube of "+n+"is"+n*n*n);
	}
}
class even extends Thread
{
	int n;
	even(int n)
	{
		this.n=n;
	}
	public void run()
	{
		System.out.println("square of "+n+"is"+n*n);
	}
}
class randomnum extends Thread
{
	public void run()
	{
		Random r=new Random();
		for(int i=0;i<15;i++)
		{
			int n=r.nextInt(100);
			if(n%2==0)
			new even(n).start();
			else
			new odd(n).start();
		}
	}
}

import  java.util.*;
public class mul
{
	public static void main(String[] args)
	{
		Randomnum rn=new Randomnum();
		rn.start();
	}
}

class square extends Thread
{
	int n;
	square(int n)
	{
		this.n=n;
	}
	public void run()
	{
		System.out.println("square of "+n+"is"+n*n);
	}
}

class cube extends Thread
{
	int n;
	cube(int n)
	{
		this.n=n;
	}
	public void run()
	{
		System.out.println("cube of"+n+"is"+n*n*n);
	}
}
class Randomnum extends Thread
{
	public void run()
	{
		Random r=new Random();
		for(int i=0;i<15;i++)
		{
			int n=r.nextInt(100);
			if(n%2==0)
				new square(n).start();
			else
				new cube(n).start();
		}
	}
}

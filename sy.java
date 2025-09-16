class print
{
	int n=1;
	public synchronized void odd()
	{
		while(n<=20)
		{
			if(n%2==0)
			{
				try
				{
					wait();
				}
				catch(InterruptedException e)
				{
					System.out.println(e.getMessage());
				}
			}
			else
			{
				System.out.println(n);
				n++;
				notify();
			}
		}
	}
	public synchronized void even()
	{
		while(n<=20)
		{
			if(n%2!=0)
			{
				try
				{
					wait();
				}
				catch(InterruptedException e)
				{
					System.out.println(e.getMessage());
				}
			}
			else
			{
				System.out.println(n);
				n++;
				notify();
			}
		}
	}
}
public class sy
{
	public static void main(String[] args)
	{
		print p=new print();
		Thread oddthread=new Thread(p::odd);
		Thread eventhread=new Thread(p::even);
		oddthread.start();
		eventhread.start();
		try
		{
			oddthread.join();
			eventhread.join();
		}
		catch(Exception e)
		{
			System.out.println("an error");
		}
	}
}

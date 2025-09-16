class printer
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
public class synchronization
{
	public static void main(String[] args)
	{
		printer p=new printer();
		Thread t1=new Thread(p::odd);
		Thread t2=new Thread(p::even);
		t1.start();
		t2.start();
		try
		{
			t1.join();
			t2.join();
		}
		catch(Exception e)
		{
			System.out.println("an error");
		}
	}
	
}

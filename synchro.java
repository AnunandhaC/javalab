public class synchro
{
	public static void main(String[] args)
	{
		display d=new display();
		sync t1=new sync(d,"hello");
		sync t2=new sync(d,"world");
		t1.start();
		t2.start();
	}
}
class display
{
	public synchronized void print(String msg)
	{
		System.out.print("["+msg);
		try
		{
			Thread.sleep(100);
		}
		catch(InterruptedException e)
		{
			System.out.println(e.getMessage());
		}
		System.out.println("]");
	}
}
class sync extends Thread
{
	display d;
	String msg;
        sync(display d,String msg)
	{
		this.d=d;
		this.msg=msg;
	}
	public void run()
	{
		d.print(msg);
	}
}

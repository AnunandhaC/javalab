import java.util.*; 
abstract class shape
{
	abstract void numberofsides();
	abstract void area();
}
class Rectangle extends shape
{
	int n;
	int l,b;
	Rectangle(int n,int l,int b)
	{
		this.n=n;
		this.l=l;
		this.b=b;	
	}
	void numberofsides()
	{
		System.out.println("sides is"+n);
	}
	void area()
	{
		System.out.println("area is"+l*b);
	}
}
public class ab
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		//Rectangle r=new Rectangle(n);
		System.out.println("enter sides");
		int n=sc.nextInt();
		System.out.println("enter l and b");
		int l=sc.nextInt();
		int b=sc.nextInt();
		 Rectangle r=new Rectangle(n,l,b);
		r.numberofsides();
		r.area();

	}
}

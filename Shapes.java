abstract class shape
{
	abstract void numberofsides();
}
class Rectangle extends shape
{
	void numberofsides()
	{
		System.out.println("rectangle has 4 sides");
	}
}
class Triangle extends shape
{
	void numberofsides()
	{
		System.out.println("triangle has 3 sides");
	}
}
class Hexagon extends shape
{
	void numberofsides()
	{
		System.out.println("hexagon has 6 sides");
	}
}
public class Shapes
{
	public static void main(String[] args)
	{
		Rectangle r=new Rectangle();
		r.numberofsides();
		Triangle t=new Triangle();
		t.numberofsides();
		Hexagon h=new Hexagon();
		h.numberofsides();
	}
}

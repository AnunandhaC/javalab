interface Animal
{
	void sound();
	void eat();
}
class dog implements Animal
{
	public void sound()
	{
		System.out.println("barks");
	}
	public void eat()
	{
		System.out.println("dog eats");
	}
}
public class inter
{
	public static void main(String[] args)
	{
		Animal d=new dog();
		d.eat();
		d.sound();
	}
}

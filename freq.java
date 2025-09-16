class frequency
{
	char s[]=new char[50];
	char c;
	int counter()
	{
		int count=0;
		int n=s.length;
		for(int i=0;i<n;i++)
		{
			if(s[i]==c)
			count++;
		}
		return count;
	}
}

public class freq
{
	public static void main(String[] args)
	{
		frequency f=new frequency();
		f.s=new char[]{'h','e','l','l','o'};
		f.c='l';
		int n=f.counter();
		System.out.println("frequency is "+n);
	}
}

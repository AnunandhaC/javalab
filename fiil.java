import java.io.*;
import java.util.*;
public class fiil
{
	public static void main(String[] args)
	{
		int c;
		char y;
		String msg;
		int sum=0;
		Scanner sc=new Scanner(System.in);
		
		File f=new File("sam.txt");
		try
		{
			boolean status=f.createNewFile();
			if(status)
			{
				System.out.println("file created");
			}
			else
			{
				System.out.println("already exists");
			}
			System.out.println("enter content");
			msg=sc.nextLine();
			FileWriter fw=new FileWriter(f);
			fw.write(msg);
			System.out.println("msg written");
			fw.close();
			FileReader fr=new FileReader(f);
			while((c=fr.read())!=-1)
			{
				int n=Integer.parseInt(c);
				System.out.print(n);
				sum=sum+n;
			}
			System.out.println("sum is"+sum);
			fr.close();
		}
		catch(Exception e)
		{
			System.out.println("an error");
		}
	}
}

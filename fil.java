import java.io.*;
public class fil
{
	public static void main(String[] args)
	{
		//String msg;
		try
		{
			char data[]=new char[50];
			File f=new File("Samp.txt");
			boolean status=f.createNewFile();
			if(status)
			{
				System.out.println("file created");
			}
			else
			{
				System.out.println("file already exists");
			}
			String msg="hello everyone";
			FileWriter fw=new FileWriter(f);
			fw.write(msg);
			System.out.println("message written");
			fw.close();
			FileReader fr=new FileReader(f);
			fr.read(data);
			System.out.print(data);
			fr.close();
		}
		catch(Exception e)
		{
			System.out.println("an error");
		}	
	}
}

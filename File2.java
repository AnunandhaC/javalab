import java.io.*;
public class File2
{
	public static void main(String[] args)
	{
		File f=new File("File2.txt");
		int c;
		char y;
		String message;
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		try
		{
			boolean status=f.createNewFile();
			if(status)
			{
				System.out.println("file created");
			}
			else
			{
				System.out.println("file already exists");
			}
			System.out.println("enter content");
			message=br.readLine();
			FileWriter fw=new FileWriter(f);
			fw.write(message);
			System.out.println("message written");
			fw.close();
			FileReader fr=new FileReader(f);
			while((c=fr.read())!=-1)
			{
				y=(char)c;
				System.out.print(y);
			}
			fr.close();
		}
		catch(Exception e)
		{
			System.out.println("an error occured");
		}
	}
}

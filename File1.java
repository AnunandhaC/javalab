import java.io.*;
public class File1
{
        public static void main(String[] args)
        {
                String message="writing to file";
                char[] data=new char[50];
                File f=new File("File1.txt");
                try
                {
                        boolean status =f.createNewFile();
                        if(status)
                        {
                                System.out.println("file created");
                        }
                        else
                        {
                                System.out.println("file already exists");
                        }
                        FileWriter fw=new FileWriter(f);
                        fw.write(message);
                        System.out.println("message written");
                        fw.close();
                        FileReader fr=new FileReader(f);
                        fr.read(data);
                        System.out.println(data);
                        fr.close();

                }
                catch(Exception e)
                {
                        System.out.println("an error occured ");
                }
        }
}

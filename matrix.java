class mat
{
	int c[][]=new int[3][3];
	void multiply(int a[][],int b[][])
	{
		int i,j,k;
		int d[][]=new int[3][3];
		for(i=0;i<3;i++)
		{
			for(j=0;j<3;j++)
			{
				d[i][j]=0;
				for(k=0;k<2;k++)
				{
					d[i][j]=d[i][j]+a[i][k]*b[k][j];
				}
				System.out.print(d[i][j]+" ");
			}
			System.out.println();
		}
	}
}

public class matrix
{
	public static void main(String[] args)
	{
		mat m=new mat();
		mat n=new mat();
		int val1[][]={{1,0},{0,1},{0,0}};
		int val2[][]={{1,0,0},{0,1,0}};
		m.c=val1;
		n.c=val2;
		mat v=new mat();
		v.multiply(m.c,n.c);
	}
}

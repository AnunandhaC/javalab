public class mat
{
	public static void main(String[] args)
	{
		mult n=new mult();
		mult r=new mult();
		int a[][]={{1,0},{0,1},{0,0}};
		int b[][]={{1,0,0},{0,1,0}};
		n.m=a;
		r.m=b;
		mult v=new mult();
		v.multiplication(n.m,r.m);
	}
}
class mult
{
	int m[][]=new int[3][3];
	void multiplication(int a[][],int b[][])
	{
		int i,j,k;
		int d[][]=new int[3][3];
		for(i=0;i<3;i++)
		{
			for(j=0;j<3;j++)
			{
				for(k=0;k<2;k++)
				{
					d[i][j]+=a[i][k]*b[k][j];
				}
				System.out.println(d[i][j]+" ");
			}
			System.out.println();
		}
	}
}

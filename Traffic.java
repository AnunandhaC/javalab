import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
class Traffic implements ActionListener
{
	JFrame f;
	JTextField R,Y,G;
	JRadioButton red,yellow,green;
	
	Traffic()
	{
		f=new JFrame("trafficlight");
		R=new JTextField();
		G=new JTextField();
		Y=new JTextField();
		red=new JRadioButton("RED");
		yellow=new JRadioButton("YELLOW");
		green=new JRadioButton("GREEN");
		
		 red.setBounds(40,50,50,30);
                yellow.setBounds(40,90,50,30);
		green.setBounds(40,130,50,30);
		R.setBounds(100,50,80,80);
		Y.setBounds(100,130,80,80);
		G.setBounds(100,210,80,80);
		
		f.add(red);
		f.add(yellow);
		f.add(green);
		f.add(R);
		f.add(Y);
		f.add(G);
		
		f.setLayout(null);
		f.setVisible(true);
		f.setSize(500,500);
		f.setResizable(false);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setBackground(Color.WHITE);
		R.setBackground(Color.WHITE);
		Y.setBackground(Color.WHITE);
		G.setBackground(Color.WHITE);

		red.addActionListener(this);
		yellow.addActionListener(this);
		green.addActionListener(this);
	}
	public void actionPerformed(ActionEvent e)
	{
		if(red.isSelected())
		{
			R.setBackground(Color.RED);
			Y.setBackground(Color.WHITE);
			G.setBackground(Color.WHITE);
		}
		if(yellow.isSelected())
		{
			R.setBackground(Color.WHITE);
			Y.setBackground(Color.YELLOW);
			G.setBackground(Color.WHITE);
		}
		if(green.isSelected())
		{
			R.setBackground(Color.WHITE);
			Y.setBackground(Color.WHITE);
			G.setBackground(Color.GREEN);
		}
	}
	public static void main(String[] args)
	{
		new Traffic();
	}
}

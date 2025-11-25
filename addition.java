import java.awt.*;
import java.awt.event.*;

class addition extends Frame implements WindowListener ,ActionListener
{
	TextField t1,t2,t3;
	Button b1;
	
	
	addition()
	{
		super("Addition");
		setSize(700,700);
		setVisible(true);
		addWindowListener(this);
		setLayout(new FlowLayout());
		
		t1=new TextField(20);
		t2=new TextField(20);
		t3=new TextField(20);		
		b1=new Button("Addition");
		
		add(t1);
		add(t2);
		add(t3);
		add(b1);
		b1.addActionListener(this);
	}
	
	public void actionPerformed(ActionEvent e)
	{
		int a,b,c=0;
		a=Integer.parseInt(t1.getText());
		b=Integer.parseInt(t2.getText());
		c=a+b;
		t3.setText(Integer.toString (c));
	}
	public void windowActivated(WindowEvent e)
	{
		
	}
	public void windowDeactivated(WindowEvent e)
	{
		
	}
	public void windowIconified(WindowEvent e)
	{
		
	}
	public void windowDeiconified(WindowEvent e)
	{
		
	}
	public void windowClosing(WindowEvent e)
	{
		System.exit(0);
	}
	public void windowClosed(WindowEvent e)
	{
		
	}
	public void windowOpened(WindowEvent e)
	{
		
	}
	public static void main(String arg[])
	{
		addition add=new addition();
	}
}
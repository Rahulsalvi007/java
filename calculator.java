import java.awt.*;
import java.awt.event.*;

class calculator extends Frame implements WindowListener,ActionListener
{
	TextField t1,t2,t3;
	
	calculator()
	{
		super("Calculator");
		setSize(500,500);
		setVisible(true);
		setLayout(new FlowLayout());
		addWindowListener(this);
		
			
		MenuBar mb=new MenuBar();
		
		Menu m1=new Menu("Calculator");
		
		MenuItem m11=new MenuItem("Addition");
		MenuItem m12=new MenuItem("Subtraction");
		MenuItem m13=new MenuItem("Multiplaction");
		MenuItem m14=new MenuItem("Division");
		MenuItem m15=new MenuItem("Exit");
		
		m1.add(m11);
		m1.add(m12);
		m1.add(m13);
		m1.add(m14);
		m1.add(m15);
		
		mb.add(m1);
		t1=new TextField(10);
		t2=new TextField(10);
		t3=new TextField(10);
		
		m11.addActionListener(this);
		m12.addActionListener(this);
		m13.addActionListener(this);
		m14.addActionListener(this);
		m15.addActionListener(this);
		
		setMenuBar(mb);
		add(t1);
		add(t2);
		add(t3);
	}
	public void actionPerformed(ActionEvent e)
	{
		int a,b,c=0;
		a=Integer.parseInt(t1.getText());
		b=Integer.parseInt(t2.getText());
		
		String s=e.getActionCommand();
		
		if(s.equals("Addition"))
			c=a+b;
		else if(s.equals("Subtraction"))
			c=a-b;
		else if(s.equals("Multiplaction"))
			c=a*b;
		else if(s.equals("Division"))
			c=a/b;
		else
			System.exit(0);
		
		t3.setText(Integer.toString(c));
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
	public void windowClosed(WindowEvent e)
	{
		
	}
	public void windowClosing(WindowEvent e)
	{
		System.exit(0);
	}
		public void windowOpened(WindowEvent e)
	{
		
	}
	public static void main(String arg[])
	{
		calculator cl=new calculator();
	}	
}
import java.awt.*;
import java.awt.event.*;

class droplist  extends Frame implements WindowListener,ItemListener
{
	Choice l1;
	TextField t1;
	
	droplist()
	{
		super("list");
		setSize(700,700);
		setVisible(true);
		setLayout(new FlowLayout());
		addWindowListener(this);
		
		
		l1=new Choice();
		t1=new TextField(20);
		l1.addItemListener(this);		
		l1.add("java");
		l1.add("C++");
		l1.add("Python");
		l1.add("DSA");
		l1.add("OS");
		add(l1);
		add(t1);		
	}
	public void itemStateChanged(ItemEvent e)
	{
		String s="";
			s=l1.getSelectedItem();
				
			t1.setText(s);	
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
		droplist li=new droplist();
	}
}
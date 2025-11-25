import java.awt.*;
import java.awt.event.*;

class chekbox2 extends Frame implements WindowListener , ActionListener , ItemListener

{
	Checkbox ch1,ch2,ch3,ch4;
	TextField t1;
	Button b1;
	
	chekbox2()
	{
		super("Checkbox");
		setSize(700,700);
		setVisible(true);
		setLayout(new FlowLayout());
		addWindowListener(this);
		
		ch1=new Checkbox("Addition");
		ch2=new Checkbox("Subtraction");
		ch3=new Checkbox("Multiplaction");
		ch4=new Checkbox("Division");
		
		t1=new TextField(50);
		b1=new Button("Button");
		add(ch1);
		add(ch2);
		add(ch3);
		add(ch4);
		add(t1);
		add(b1);
		b1.addActionListener(this);	

			ch1.addItemListener(this);
			ch2.addItemListener(this);
			ch3.addItemListener(this);
			ch4.addItemListener(this);
	}
	public void itemStateChanged(ItemEvent e)
	{
		String s="";
		if(ch1.getState()==true)
			s=s+""+ch1.getLabel();
		
		 if(ch2.getState()==true)
			s=s+""+ch2.getLabel();
		
		 if(ch3.getState()==true)
			s=s+""+ch3.getLabel();
		
		 if(ch4.getState()==true)
			s=s+""+ch4.getLabel();
		
		t1.setText(s);
	}
	public void actionPerformed(ActionEvent e)
	{
		
	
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
		chekbox2 che=new chekbox2();
	}
}
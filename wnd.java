import java.awt.*;
import java.awt.event.*;

class wnd extends Frame implements WindowListener,ActionListener
{
	
		Label l1,l2,l3;
		TextField t1,t2,t3;
		Button b1,b2,b3,b4;
	wnd()
	{
		
			super("Event");
			setSize(700,700);
			setVisible(true);
			setLayout(new FlowLayout());
			addWindowListener(this);
			
			l1=new Label("Enter First Value");
			l2=new Label("Enter Second Value");
			l3=new Label("Addition Is ");
			
			t1=new TextField(10);			
			t2=new TextField(10);			
			t3=new TextField(10);

			b1=new Button("Addition");
			b2=new Button("Subtraction");
			b3=new Button("Multiplication");
			b4=new Button("Division");
			
			add(l1);
			add(t1);
			add(l2);
			add(t2);
			add(l3);
			add(t3);
			add(b1);
			add(b2);
			add(b3);
			add(b4);
			
			b1.addActionListener(this);
			b2.addActionListener(this);
			b3.addActionListener(this);
			b4.addActionListener(this);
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
		
		public void actionPerformed(ActionEvent e)
		{
			int a,b,c=0;
			a=Integer.parseInt(t1.getText());
			b=Integer.parseInt(t2.getText());
			
			String	s=e.getActionCommand();
			
			if(s.equals("Addition"))
				c=a+b;
			else if(s.equals("Subtraction"))
				c=a-b;
			else if(s.equals("Multiplication"))
				c=a*b;
			else
				c=a/b;
			t3.setText(Integer.toString(c));
		}
		public static void main(String arg[])
		{
			wnd w=new wnd();
		}
	}

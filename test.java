import java.applet.*;
import java.awt.*;
/*
<applet code="test" width="500" height=500>
</applet>
*/

public class test extends Applet
{
	public void init()
	{
		showStatus("I am in INIT Mrthod");
		try { Thread.sleep(2000);} catch(Exception e){}
	}
	public void start()
	{
		showStatus("I am in START Mrthod");
		try 
		{
			Thread.sleep(2000);
			
		} 
		catch(Exception e)
		{
			
		}
	}				
	public void paint(Graphics g)
	{
	setBackground(Color.blue);
	
	g.setColor(Color.yellow);	
	g.drawString("My Applet Code Line1",100,100);
	
	g.setColor(Color.white);
	g.drawString("My Applet Code Line2",100,120);
	
	//showStatus("This is Message For Status Bar");
	showStatus("I am in PAINT Mrthod");
	}
	public void stop()
	{
		showStatus("I am in STOP Mrthod");
		try { Thread.sleep(2000);} catch(Exception e){}
	}
	public void destroy()
	{
		showStatus("I am in DESTROY Mrthod");
		try { Thread.sleep(2000);} catch(Exception e){}
	}	
}
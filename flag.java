import java.applet.*;
import java.awt.*;

//<applet code="flag" width=500 height=500> </applet>

public class flag extends Applet
{
	public void paint(Graphics g)
	{
		g.setColor(Color.orange);		
		g.fillRect(100,100,200,50);
		
		g.setColor(Color.white);		
		g.fillRect(100,150,200,50);
		
		g.setColor(Color.green);		
		g.fillRect(100,200,200,50);
		
		g.setColor(Color.blue);				
		g.fillOval(178,160,35,35);
		
		g.setColor(Color.black);		
		g.drawLine(100,100,100,500);
	}
}
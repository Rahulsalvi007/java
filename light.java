import java.applet.*;
import java.awt.*;
import java.util.*;

	/*<applet code="light" width=700 height=700></applet>*/
public class light extends Applet
{
	public void paint(Graphics g)
	{
		int l,m,n,left=0,top=0;
		Color c;
		l=m=n=0;
		Random r=new Random();
		
		for(int i=1;i<=250;i++)
		{
			c=new Color(l,m,n);
			l=Math.abs(r.nextInt())%255;
			m=Math.abs(r.nextInt())%255;
			n=Math.abs(r.nextInt())%255;
			
			left=Math.abs(r.nextInt())%700;
			top=Math.abs(r.nextInt())%700;
			g.setColor(c);
			g.fillOval(left,top,100,100);
			try
			{
				Thread.sleep(100);
				
			}
			catch(Exception e)
			{
				
			}
		}
	}
}
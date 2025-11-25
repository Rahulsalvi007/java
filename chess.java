import java.applet.*;
import java.awt.*;
/*
<applet code="chess" width="800" height="800">
</applet>
*/
public class chess extends Applet
{
	public void paint(Graphics g)
	{
	int i,j,left=0,top=0;
	boolean b=false;
	for(i=1;i<=64;i++)
	{
		if(b==false)
		{
			b=true;
			g.setColor(Color.black);
		}
		else
		{
			b=false;
			g.setColor(Color.white);
		}
		g.fillRect(left,top,100,100);
		left=left+100;
		
		if(left>=800)
		{
			left=0;
			top=top+100;
			if(b==false)
				b=true;
			else
				b=false;
		}
	}
}
}
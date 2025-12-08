package pobj.pinboard.editor.tools;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import pobj.pinboard.document.Clip;
import pobj.pinboard.document.ClipRect;
import pobj.pinboard.editor.EditorInterface;

public class ToolRect implements Tool{
	private double x1,x2,y1,y2;
	private boolean dragging=false;
	
	public void press(EditorInterface i,MouseEvent e) {
		if(e.isPrimaryButtonDown()) {
			x1=x2=e.getX();
			y1=y2=e.getY();
			dragging=true;
		}
	}
	
	public void drag(EditorInterface i, MouseEvent e) {
		if(dragging) {
			x2=e.getX();
			y2=e.getY();
		}
	}
	
	public void release(EditorInterface i, MouseEvent e) {
		if(dragging) {
			dragging=false;
			x2=e.getX();
			y2=e.getY();
			Clip c=new ClipRect(x1,y1,x2,y2,Color.BLUE);
			i.getBoard().addClip(c);
					
		}
	}
		
		public void drawFeedback(EditorInterface i, GraphicsContext gc) {
			if(!dragging)return;
			double left=Math.min(x1, x2);
			double top=Math.min(y1, y2);
			double width=Math.abs(x2-x1);
			double height=Math.abs(y2-y1);
			
			gc.setStroke(Color.BLUE);
			gc.strokeRect(left,top,width,height);
		}
		
		public String getName(EditorInterface i) {
			return "Rectangle tool";
		}
		
		
}

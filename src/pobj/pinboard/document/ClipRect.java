package pobj.pinboard.document;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class ClipRect extends AbstractClip{
	
	public ClipRect(double left, double top, double right, double bottom, Color color) {
		super(left,top,right,bottom,color);
	}
	
	public void draw(GraphicsContext ctx) {
		ctx.setFill(getColor());
		double left=getLeft();
		double top=getTop();
		double width=getRight()-getLeft();
		double height=getBottom()-getTop();
		ctx.fillRect(left,top,width,height);
	}
	
	public Clip copy() {
		return new ClipRect(getLeft(),getTop(),getRight(),getBottom(),getColor());
	}
}
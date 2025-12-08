package pobj.pinboard.document;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class ClipEllipse extends AbstractClip {
	
	public ClipEllipse(double left,double top,double right, double bottom, Color color) {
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
	
	public boolean isSelected(double x, double y) {
		double cx=(getLeft()+getRight()/2.0);
		double cy=(getTop()+getBottom()/2.0);
		double rx=(getRight()-getLeft()/2.0);
		double ry=(getBottom()-getTop()/2.0);
		if(rx==0|| ry==0) return false;
		double nx=(x-cx)/rx;
		double ny=(y-cy)/ry;
		return nx*nx+ny*ny<=1.0;
		
		
	}
	
	
	public Clip copy() {
		return new ClipEllipse(getLeft(),getTop(),getRight(),getBottom(),getColor());
	}

}

package pobj.pinboard.document;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class ClipRect implements Clip{
	private double left, top, right, bottom;
	private Color color;
	
	public ClipRect(double left, double top, double right, double bottom, Color color) {
		this.left=left;
		this.top=top;
		this.right=right;
		this.bottom=bottom;
		this.color=color;
	}
	
	public double getLeft() {
		return left;
	}
	
	public double getTop() {
		return top;
	}
	
	public double getRight() {
		return right;
	}
	
	public double getBottom() {
		return bottom;
	}
	
	public void setGeometry(double left, double top, double right, double bottom) {
		this.left=left;
		this.top=top;
		this.right=right;
		this.bottom=bottom;
	}
	
	public void move(double x, double y) {
		this.left+=x;
		this.right+=x;
		this.top+=y;
		this.bottom+=y;
	}
	
	public void setColor(Color c) {
		this.color=c;
	}
	
	public Color getColor() {
		return color;
	}
	
	public Clip copy() {
		return new ClipRect(left,top,right,bottom,color);
	}
	
	public void draw(GraphicsContext ctx) {
		ctx.setFill(color);
		ctx.fillRect(left, top, right-left, bottom-top);
	}
	
	public boolean isSelected(double x, double y) {
		return x>=left && x<=right && y>=top && y<=bottom;
	}
	
	
}
package pobj.pinboard.document;

import javafx.scene.paint.Color;

public abstract class AbstractClip implements Clip{
	private double left,top,right,bottom;
	private Color color;
	
	protected AbstractClip(double left, double top, double right, double bottom, Color color) {
		setGeometry(left,top,right,bottom);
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
		this.left=Math.min(left, right);
		this.right=Math.max(left, right);
		this.top=Math.min(top, bottom);
		this.bottom=Math.max(top, bottom);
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
	
	public boolean isSelected(double x, double y) {
		return x>=left && x<=right && y>=top && y<=bottom;
	}
	
	
}

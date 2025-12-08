package pobj.pinboard.document;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class ClipImage extends AbstractClip {
	private Image image;
	
	public ClipImage(double left,double top,File filename) throws FileNotFoundException{
		super(left,top,left,top,Color.WHITE);
		
		image=new Image(new FileInputStream(filename.getAbsolutePath()));
		double right=left+image.getWidth();
		double bottom=top+image.getHeight();
		setGeometry(left,top,right,bottom);
	}
	
	public void draw(GraphicsContext ctx) {
		if(image!=null) {
			ctx.drawImage(image,getLeft(),getTop());
		}
	}
	
	public Clip copy() {
		ClipImage c;
		try {
			c=new ClipImage(getLeft(),getTop(),File.createTempFile("dummy", "img"));
		}catch(Exception e) {
			return new ClipRect(getLeft(),getTop(),getRight(),getBottom(),Color.GRAY);
		}
		return c;
	}

}

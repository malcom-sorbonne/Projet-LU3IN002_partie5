package pobj.pinboard.document;
import java.util.List;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.util.ArrayList;

public class Board {
	private List<Clip> contents;
	
	public Board() {
		contents=new ArrayList<Clip>();
	}
	
	public List<Clip>getContents(){
		return contents;
	}
	
	public void addClip(Clip clip) {
		contents.add(clip);
	}
	
	public void addClip(List<Clip> clip) {
		contents.addAll(clip);
	}
	
	public void removeClip(Clip clip) {
		contents.remove(clip);
	}
	
	public void removeClip(List<Clip> clip) {
		contents.removeAll(clip);
	}
	
	public void draw(GraphicsContext gc) {
		double width=gc.getCanvas().getWidth();
		double height=gc.getCanvas().getHeight();
		gc.setFill(Color.WHITE);
		gc.fillRect(0, 0, width, height);
		
		for(Clip clip:contents) {
			clip.draw(gc);
		}
		
	}
}
}

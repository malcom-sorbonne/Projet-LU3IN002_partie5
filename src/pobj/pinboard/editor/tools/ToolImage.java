package pobj.pinboard.editor.tools;

import java.io.File;
import java.io.FileNotFoundException;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.MouseEvent;
import javafx.stage.FileChooser;
import pobj.pinboard.document.ClipImage;
import pobj.pinboard.editor.EditorInterface;

public class ToolImage implements Tool{
	private File imageFile;
	private double x,y;
	private boolean dragging=false;
	
	private void ensureImageFile(EditorInterface i) {
		if(imageFile==null) {
			FileChooser chooser=new FileChooser();
			imageFile=chooser.showOpenDialog(null);
		}
	}	
	
	
	public void press(EditorInterface i,MouseEvent e) {
		ensureImageFile(i);
		if(imageFile==null)return;
			x=e.getX();
			y=e.getY();
			dragging=true;
		}
	}
	
	public void drag(EditorInterface i, MouseEvent e) {
		if(!dragging)return;
			x=e.getX();
			y=e.getY();
		
	}
	
	public void release(EditorInterface i, MouseEvent e) {
		if(!dragging || imageFile==null)return; 
			dragging=false;
			x=e.getX();
			y=e.getY();
			try {
				i.getBoard().addClip(new ClipImage(x,y,imageFile));
			}catch(FileNotFoundException ex) {
				Alert alert=new Alert(AlertType.ERROR,"Image file not found: "+imageFile);
				alert.showAndWait();	
		}
	}
		
		public void drawFeedback(EditorInterface i, GraphicsContext gc) {
		}
		
		public String getName(EditorInterface i) {
			return "Image tool";
		}
		
		
}

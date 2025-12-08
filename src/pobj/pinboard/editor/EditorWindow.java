package pobj.pinboard.editor;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Separator;
import javafx.scene.control.ToolBar;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import pobj.pinboard.document.Board;
import pobj.pinboard.editor.tools.Tool;
import pobj.pinboard.editor.tools.ToolEllipse;
import pobj.pinboard.editor.tools.ToolRect;


public class EditorWindow implements EditorInterface {
	private Stage stage;
	private Board board;
	private Canvas canvas;
	private Label status;
	private Tool currentTool;
	private Selection selection=null;
	private CommandStack commandStack=null;
	
	public EditorWindow(Stage stage) {
		this.stage=stage;
		this.board=new Board();
		stage.setTitle("PinBoard - TME9");
		MenuBar menuBar=buildMenuBar();
		ToolBar toolBar=buildToolBar();
		canvas=new Canvas(800,600);
		status=new Label("No tool selected");
		
		VBox root=new VBox();
		root.getChildren().addAll(menuBar,toolBar,canvas,new Separator(),status);
		Scene scene=new Scene(root);
		stage.setScene(scene);
		
		canvas.setOnMousePressed(e->handleMousePressed(e));
		canvas.setOnMouseDragged(e->handleMouseDragged(e));
		canvas.setOnMouseReleased(e->handleMouseReleased(e));
 		
		stage.show();
		setCurrentTool(new ToolRect());
	}
	
	private MenuBar buildMenuBar() {
		Menu menuFile=new Menu("File");
		MenuItem itemNew=new MenuItem("New");
		MenuItem itemClose=new MenuItem("Close");
		
		itemNew.setOnAction((e->new EditorWindow(new Stage())));
		itemClose.setOnAction(e->stage.close());
		
		menuFile.getItems().addAll(itemNew,itemClose);
		
		Menu menuTools=new Menu("Tools");
		MenuItem rectTool=new MenuItem("Rectangle");
		MenuItem ellipseTool=new MenuItem("Ellipse");
		rectTool.setOnAction(e->setCurrentTool(new ToolRect()));
		ellipseTool.setOnAction(e->setCurrentTool(new ToolEllipse()));
		menuTools.getItems()
.addAll(rectTool,ellipseTool);
		return new MenuBar(menuFile,menuTools);
	}
	
	private ToolBar buildToolBar() {
		Button rectButton=new Button("Rect");
		Button ellipseButton=new Button("Ellipse");
		
		rectButton.setOnAction(e->setCurrentTool(new ToolRect()));
		ellipseButton.setOnAction(e->setCurrentTool(new ToolEllipse()));
		
		return new ToolBar(rectButton,ellipseButton);
	}
	
	private void setCurrentTool(Tool tool) {
		this.currentTool=tool;
		if(status!=null && tool!=null) {
			status.setText(tool.getName(this));
		}
	}
	
	private void handleMousePressed(MouseEvent e) {
		if(currentTool!=null) {
			currentTool.press(this, e);
			draw();
		}
	}
	
	private void handleMouseDragged(MouseEvent e) {
		if(currentTool!=null) {
			currentTool.drag(this, e);
			draw();
		}
	}
	
	private void handleMouseReleased(MouseEvent e) {
		if(currentTool!=null) {
			currentTool.release(this, e);
			draw();
		}
	}
	
	public void draw() {
		GraphicsContext gc=canvas.getGraphicsContext2D();
		board.draw(gc);
		if(currentTool!=null) {
			currentTool.drawFeedback(this,gc);
		};
	}
	
	public Board getBoard() {
		return board;
	}
	
	public Selection getSelection() {
		return selection;
	}
	
	public CommandStack getUndoStack() {
		return commandStack;
	}
}

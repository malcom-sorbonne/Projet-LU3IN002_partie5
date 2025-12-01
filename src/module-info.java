module pobj.pinboard {
	exports pobj.pinboard.editor;
	exports pobj.pinboard.document.test;
	exports pobj.pinboard.document;
	requires javafx.base;
	requires javafx.graphics;
	requires transitive javafx.controls;
	requires org.junit.jupiter.api;
}

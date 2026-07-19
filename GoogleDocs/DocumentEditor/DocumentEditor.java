package DocumentEditor;

import Document.Document;
import DocumentElement.ImageElement;
import DocumentElement.NewLine;
import DocumentElement.TextElement;
import Persistence.Persistence;

public class DocumentEditor {
	
	private Document document;
	private Persistence persistence;
	private String renderDocument = "";
	
	public DocumentEditor(Document document, Persistence persistence) {
		this.document = document;
		this.persistence = persistence;
	}
	
	public void addText(String text) {
		document.addElement(new TextElement(text));
	}
	
	public void addImage(String imagePath) {
		document.addElement(new ImageElement(imagePath));
	}
	
	public void addNewLine() {
		document.addElement(new NewLine());
	}
	
	public String render() {
		if(renderDocument.isEmpty()) {
			renderDocument = document.render();
		}
		
		return renderDocument;
	}
	
	public void save(String data) {
		persistence.save(data);
	}
}

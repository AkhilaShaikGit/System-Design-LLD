package Client;

import Document.Document;
import DocumentEditor.DocumentEditor;
import Persistence.FileStorage;
import Persistence.Persistence;

public class DocumentEditorClient {
	
	public static void main(String[] args) {
		Document document = new Document();
		Persistence persistence = new FileStorage();
		
		DocumentEditor editor = new DocumentEditor(document, persistence);
		
		editor.addText("Hi, There!");
		editor.addNewLine();
		editor.addImage("picture.png");
		editor.addNewLine();
		
		System.out.println(editor.render());
		
		editor.save(editor.render());
		
	}

}

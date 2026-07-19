package Document;

import java.util.ArrayList;
import java.util.List;

import DocumentElement.DocumentElement;

public class  Document {
	
	List<DocumentElement> documentElement = new ArrayList<DocumentElement>();
	
	public void addElement(DocumentElement element) {
		documentElement.add(element);
	}
	
	public String render() {
		StringBuilder result = new StringBuilder();
		for(DocumentElement element : documentElement) {
			result.append(element.render());
		}
		return result.toString();
		
	}
	

}
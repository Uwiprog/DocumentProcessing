package txt;

import core.Document;
import core.DocumentProcessor;

public class PlainTextProcessor extends DocumentProcessor {
    public void process(Document doc) {
        System.out.println("Processing plain text document...");
        printDocument(doc);
    }
}

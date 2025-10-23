package app;

import core.Document;
import txt.PlainTextProcessor;

public class MainApp {
    public static void main(String[] args) {
        Document doc = new Document("Document Process System", "This is a simple modular Java program.");
        PlainTextProcessor processor = new PlainTextProcessor();
        processor.process(doc);
    }
}

package core;

public class DocumentProcessor {
    public void printDocument(Document doc) {
        System.out.println("=== Document Info ===");
        doc.showInfo();
        System.out.println("=====================");
    }
}

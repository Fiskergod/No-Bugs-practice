package homework_javaPatterns.adapter.document;

public class Main {
    static void main(String[] args) {
        Document doc = new DocDocument();
        doc.open();

        Document pdf = new PdfAdapter(new PdfConverter());
        pdf.open();
    }
}
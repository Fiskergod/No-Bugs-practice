package homework_javaPatterns.adapter.document;

public class PdfAdapter implements Document {
    private PdfConverter pdfConverter;

    public PdfAdapter(PdfConverter pdfConverter) {
        this.pdfConverter = pdfConverter;
    }

    @Override
    public void open() {
        pdfConverter.convertToPdf();
        System.out.println("Открываем полученный файл.");
    }
}
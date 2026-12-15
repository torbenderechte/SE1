
//! JDK doesnt know itextpdf so this will yield an error
import com.itextpdf.kernel.pdf.PdfDocument;

void main() {

    final PdfWriter writer = new PdfWriter("helloWorld.pdf");

    final PdfDocument pdf = new PdfDocument(writer);

    final Document document =
            new Document(pdf, PageSize.A8.rotate());

    document.add(new Paragraph("Hello World!").
            setFontColor(ColorConstants.MAGENTA).
            setFontSize(20));

    document.close();


}
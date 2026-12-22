
//! JDK doesnt know itextpdf so this will yield an error

//= How to implement maven dependencies:
// 1. Make sure you have a pom.xml file in the project root (not inside src)
//    -> If newly created: Right-click pom.xml -> Add as Maven Project
//    -> Check <maven.compiler.source/target> matches your JDK and <sourceDirectory>src</sourceDirectory> is set if needed
// 2. Open https://mvnrepository.com/
// 3. Search for the library/package name (e.g. itext-core or itextpdf)
// 4. Click on the matching artifact (check groupId and usages)
// 5. Choose a version, stay on the "Maven" tab, and copy the <dependency> XML block
// 6. Paste it inside <dependencies>...</dependencies> in your pom.xml file
// 7. Save and click the Maven reload icon in the top right to download it
// 8. Verify the library appears on the left under "External Libraries" (you can expand it to browse all classes)
// 9. Use the classes in your Java file and press Option + Enter (or use autocomplete) to add the import statements at the top

import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;


void main() throws FileNotFoundException {

    final PdfWriter writer = new PdfWriter("helloWorld.pdf");

    final PdfDocument pdf = new PdfDocument(writer);

    final Document document = new Document(pdf, PageSize.A8.rotate());

    document.add(new Paragraph("Hello World!").
            setFontColor(ColorConstants.MAGENTA).
            setFontSize(20));

    document.close();

}
package Backend.util;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.FileOutputStream;

public class PdfGenerator {

    public static void generate(double total) throws Exception {

        Document document = new Document();
        PdfWriter.getInstance(document, new FileOutputStream("RoomRentBill.pdf"));

        document.open();
        document.add(new Paragraph("ROOM RENT BILL"));
        document.add(new Paragraph("-------------------------"));
        document.add(new Paragraph("Total Amount : ₹ " + total));
        document.close();
    }
}

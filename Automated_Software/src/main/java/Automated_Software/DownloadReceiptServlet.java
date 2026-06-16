package Automated_Software;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

@WebServlet("/DownloadReceiptServlet")
public class DownloadReceiptServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int feeId = Integer.parseInt(request.getParameter("fee_id"));

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=FeeReceipt.pdf");

        Document document = new Document(PageSize.A4);

        try {
            PdfWriter.getInstance(document, response.getOutputStream());
            document.open();

            // ================= LOGO =================
            try {
                String logoPath = getServletContext().getRealPath("/assets/images/logo.png");
                Image logo = Image.getInstance(logoPath);
                logo.scaleToFit(100, 100);
                logo.setAlignment(Image.ALIGN_CENTER);
                logo.setSpacingAfter(10);
                document.add(logo);
            } catch (Exception e) {
                System.out.println("Logo not found: " + e.getMessage());
            }

            // ================= TITLE =================
            Font titleFont = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
            Paragraph title = new Paragraph("Student Fee Receipt", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(20);
            document.add(title);

            // ================= DATABASE =================
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "SELECT f.*, s.name FROM fees f " +
                    "JOIN student_accounts s ON f.student_id = s.student_id " +
                    "WHERE f.fee_id=?");

            ps.setInt(1, feeId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                PdfPTable table = new PdfPTable(2);
                table.setWidthPercentage(85);
                table.setSpacingBefore(10f);
                table.setSpacingAfter(10f);

                addRow(table, "Student ID", "STU" + rs.getInt("student_id"));
                addRow(table, "Student Name", rs.getString("name"));
                addRow(table, "Course", rs.getString("course"));
                addRow(table, "Payment Date", String.valueOf(rs.getDate("payment_date")));
                addRow(table, "Total Fee", "Rs. " + rs.getDouble("total_fee"));
                addRow(table, "Paid Amount", "Rs. " + rs.getDouble("paid_amount"));
                addRow(table, "Due Amount", "Rs. " + rs.getDouble("due_amount"));
                addRow(table, "Status", rs.getString("status"));

                document.add(table);

                // ============== FOOTER NOTE ==============
                Paragraph footer = new Paragraph(
                        "This is a computer-generated receipt and does not require a signature.");
                footer.setAlignment(Element.ALIGN_CENTER);
                footer.setSpacingBefore(20);
                footer.setFont(new Font(Font.FontFamily.HELVETICA, 10, Font.ITALIC));
                document.add(footer);
            }

            rs.close();
            ps.close();
            con.close();
            document.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addRow(PdfPTable table, String key, String value) {
        Font keyFont = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
        Font valueFont = new Font(Font.FontFamily.HELVETICA, 12);

        PdfPCell cell1 = new PdfPCell(new Phrase(key, keyFont));
        PdfPCell cell2 = new PdfPCell(new Phrase(value, valueFont));

        cell1.setPadding(8);
        cell2.setPadding(8);

        table.addCell(cell1);
        table.addCell(cell2);
    }
}

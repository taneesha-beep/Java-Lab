import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class mpjass05 extends HttpServlet {

    Connection con;

    @Override
    public void init() throws ServletException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/complaintdb",
                "root",
                "Taneesha22!"
            );
            if (con == null) {
                throw new ServletException("Connection is null after getConnection()");
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException("DB init failed: " + e.getMessage());
        }
    }

    // INSERT (POST)
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String category = request.getParameter("category");
            String description = request.getParameter("description");
            String status = request.getParameter("status");

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO complaints VALUES (?, ?, ?, ?)"
            );
            ps.setInt(1, id);
            ps.setString(2, category);
            ps.setString(3, description);
            ps.setString(4, status);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                out.println("<h2>Complaint Submitted Successfully</h2>");
            } else {
                out.println("<h2>Error inserting complaint</h2>");
            }
        } catch (Exception e) {
            out.println("<h2>Error: " + e.getMessage() + "</h2>");
            e.printStackTrace();
        }
    }

    // RETRIEVE (GET)
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            int id = Integer.parseInt(request.getParameter("searchId"));

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM complaints WHERE complaint_id=?"
            );
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                out.println("<h2>Status: " + rs.getString("status") + "</h2>");
            } else {
                out.println("<h2>Complaint not found</h2>");
            }
        } catch (Exception e) {
            out.println("<h2>Error: " + e.getMessage() + "</h2>");
            e.printStackTrace();
        }
    }
}

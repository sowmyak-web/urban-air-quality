import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import java.time.LocalDate;

public class AQIServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        String aqi      = request.getParameter("aqi");
        String category = request.getParameter("category");

        System.out.println("=== AQIServlet Called ===");
        System.out.println("aqi=" + aqi + ", category=" + category);

        if (aqi == null || aqi.isEmpty() ||
            category == null || category.isEmpty()) {
            response.getWriter().println("ERROR: Missing fields.");
            return;
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/air_quality_db", "root", "root123");

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO aqi_data(aqi_value, category, recorded_date) VALUES(?,?,?)");

            ps.setInt(1, Integer.parseInt(aqi));
            ps.setString(2, category);
            ps.setDate(3, Date.valueOf(LocalDate.now()));

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("=== AQI INSERTED SUCCESSFULLY ===");
                response.getWriter().println("AQI submitted successfully!");
            } else {
                response.getWriter().println("Insert failed — 0 rows affected.");
            }
            con.close();

        } catch (ClassNotFoundException e) {
            response.getWriter().println("ERROR: Driver not found - " + e.getMessage());
            e.printStackTrace();
        } catch (SQLException e) {
            response.getWriter().println("ERROR: Database error - " + e.getMessage());
            e.printStackTrace();
        } catch (NumberFormatException e) {
            response.getWriter().println("ERROR: AQI must be a number - " + e.getMessage());
            e.printStackTrace();
        }
    }
}
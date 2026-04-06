import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class PollutantServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        String pollutant = request.getParameter("pollutant");
        String conc      = request.getParameter("concentration");

        System.out.println("=== PollutantServlet Called ===");
        System.out.println("pollutant=" + pollutant + ", conc=" + conc);

        if (pollutant == null || pollutant.isEmpty() ||
            conc      == null || conc.isEmpty()) {
            response.getWriter().println("ERROR: Missing fields.");
            return;
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/air_quality_db", "root", "root123");

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO pollutant_data(pollutant_name, concentration) VALUES(?,?)");

            ps.setString(1, pollutant);
            ps.setDouble(2, Double.parseDouble(conc));

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("=== POLLUTANT INSERTED SUCCESSFULLY ===");
                response.getWriter().println("Pollutant data added successfully!");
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
            response.getWriter().println("ERROR: Invalid concentration - " + e.getMessage());
            e.printStackTrace();
        }
    }
}

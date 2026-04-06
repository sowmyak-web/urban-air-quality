import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class LocationServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        String name = request.getParameter("locName");
        String area = request.getParameter("area");
        String city = request.getParameter("city");
        String lat  = request.getParameter("lat");
        String lon  = request.getParameter("lon");

        System.out.println("=== LocationServlet Called ===");
        System.out.println("name=" + name + ", area=" + area + ", city=" + city + ", lat=" + lat + ", lon=" + lon);

        if (name == null || name.isEmpty() ||
            area == null || area.isEmpty() ||
            city == null || city.isEmpty() ||
            lat  == null || lat.isEmpty()  ||
            lon  == null || lon.isEmpty()) {
            response.getWriter().println("ERROR: Missing fields.");
            return;
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/air_quality_db", "root", "root123");

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO location(location_name, area, city, latitude, longitude) VALUES(?,?,?,?,?)");

            ps.setString(1, name);
            ps.setString(2, area);
            ps.setString(3, city);
            ps.setDouble(4, Double.parseDouble(lat));
            ps.setDouble(5, Double.parseDouble(lon));

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("=== LOCATION INSERTED SUCCESSFULLY ===");
                response.getWriter().println("Location registered successfully!");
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
            response.getWriter().println("ERROR: Invalid lat/lon - " + e.getMessage());
            e.printStackTrace();
        }
    }
}
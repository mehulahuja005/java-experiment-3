import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class EmployeeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String id = request.getParameter("empId");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/company", "root", "root");

            Statement st = con.createStatement();
            String query = (id != null && !id.isEmpty())
                ? "SELECT * FROM employee WHERE id=" + id
                : "SELECT * FROM employee";

            ResultSet rs = st.executeQuery(query);

            out.println("<h3>Employee Records:</h3>");
            while (rs.next()) {
                out.println("ID: " + rs.getInt("id") + ", Name: " + rs.getString("name")
                        + ", Salary: " + rs.getDouble("salary") + "<br>");
            }

            con.close();
        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
        }
        out.close();
    }
}

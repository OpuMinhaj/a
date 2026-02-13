import java.io.IOException;
import java.sql.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class ProfileServlet extends HttpServlet{
    protected void doGet(HttpServletRequest req,HttpServletResponse res)
            throws ServletException,IOException{
                HttpSession session = req.getSession(false);
                Long userId = (Long) session.getAttribute("userId");

                String url="jdbc:oracle:thin:@localhost:1521:orcl";

                String sql=
                    "SELECT u.USERNAME ,u.USER_MAIL,p.BIO" +
                    "FROM USERS u LEFT JOIN USER_PROFILES p" +
                    "ON u.USER_ID = p.USER_ID" +
                    "WHERE u.USER_ID = ?";
                
                try{
                    Class.forName("oracle.jdbc.driver.OracleDriver");

                    try(Connection conn = DriverManager.getConnection(url,"info","pro");
                        PreparedStatement ps = conn.prepareStatement(sql)){

                            ps.setLong(1,userId);

                            ResultSet rs = ps.executeQuery();

                            if(rs.next()){
                                req.setAttribute("username",rs.getString("USERNAME"));
                                req.setAttribute("mail",rs.getString("USER_MAIL"));
                                req.setAttribute("bio",rs.getString("BIO"));
                            }
                        }
                }catch(Exception e){
                    e.printStackTrace();
                }
                req.getRequestDispatcher("/profile.jsp").forward(req,res);
    }
}
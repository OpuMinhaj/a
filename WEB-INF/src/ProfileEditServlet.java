import java.io.IOException;
import java.sql.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;


public class ProfileEditServlet extends HttpServlet{
    protected void doPost(HttpServletRequest req,HttpServletResponse res)
            throws ServletException,IOException{
                req.setCharacterEncoding("UTF-8");

                HttpSession session = req.getSession(false);
                Long userId = (Long) session.getAttribute("userId");

                String bio = req.getParameter("bio");

                String url = "jdbc:oracle:thin:@localhost:1521:orcl";

                String sql = 
                    "MERGE INTO USER_PROFILES p" +
                    "USING dual ON (p.USER_ID = ?) " +
                    "WHEN MATCHED THEN UPDATE SET BIO=? "+
                    "WHEN NOT MATCHED THEN INSERT(USER_ID,BIO) VALUES (?,?)";

                try{
                    Class.forName("oracle.jdbc.driver.OracleDriver");

                    try(Connection conn = DriverManager.getConnection(url,"info","pro");
                        PreparedStatement ps = conn.prepareStatement(sql)){
                            
                            ps.setLong(1,userId);
                            ps.setString(2,bio);
                            ps.setLong(3,userId);
                            ps.setString(4,bio);

                            ps.executeUpdate();
                        }
                }catch(Exception e){
                    e.printStackTrace();
                }
                res.sendRedirect("profile");
            }
}
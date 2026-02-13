import java.io.IOException;
import java.sql.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

public class PostServlet extends HttpServlet{
    protected void doPost(HttpServletRequest req,HttpServletResponse res)
            throws ServletException,IOException{
                HttpSession session = req.getSession(false);
                if(session==null ||session.getAttribute("userId")==null){
                    res.sendRedirect(req.getContextPath() + "/login.jsp");
                    return;
                }
                Long userId = (Long) session.getAttribute("userId");
                String content = req.getParameter("content");

                if(content==null||content.isBlank()){
                    res.sendRedirect(req.getContextPath()+"/timeline");
                    return;
                }
                if(content.length() > 280){
                    content = content.substring(0,280);
                }
                String url = "jdbc:oracle:thin:@localhost:1521:orcl";
                String dbUser = "info";
                String dbPass = "pro";

                String sql = "INSERT INTO POSTS(USER_ID,CONTENT) VALUES(?,?)";

                try{
                    Class.forName("oracle.jdbc.driver.OracleDriver");

                    try(Connection conn = DriverManager.getConnection(url, dbUser, dbPass);
                        PreparedStatement ps = conn.prepareStatement(sql)){
                            ps.setLong(1,userId);
                            ps.setString(2,content);

                            ps.executeUpdate();
                        }

                        res.sendRedirect(req.getContextPath() +"/timeline");
                }catch(Exception e){
                    req.setAttribute("error","投稿に失敗しました"+e.getMessage());
                    req.getRequestDispatcher("/timeline.jsp").forward(req,res);
                }
            }
}
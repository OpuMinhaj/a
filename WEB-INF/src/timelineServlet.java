
あなた:
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class timelineServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            res.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        String url = "jdbc:oracle:thin:@localhost:1521:orcl";
        String dbUser = "info";
        String dbPass = "pro";

        String sql =
            "SELECT u.USERNAME, p.CONTENT, p.CREATED_AT " +
            "FROM POSTS p " +
            "JOIN USERS u ON u.USER_ID = p.USER_ID " +
            "ORDER BY p.CREATED_AT DESC";

        List<Post> postList = new ArrayList<>();

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            try (Connection conn = DriverManager.getConnection(url, dbUser, dbPass);
                 PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    postList.add(new Post(
                        rs.getString("USERNAME"),
                        rs.getString("CONTENT"),
                        rs.getTimestamp("CREATED_AT")
                    ));
                }
            }

        } catch (Exception e) {
            req.setAttribute("error", "タイムライン取得エラー: " + e.getMessage());
        }

        req.setAttribute("postList", postList);
        req.getRequestDispatcher("/timeline.jsp").forward(req, res);
    }
}

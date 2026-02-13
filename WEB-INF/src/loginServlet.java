import java.io.IOException;
import java.sql.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class loginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String mail = req.getParameter("mail");
        String password = req.getParameter("password");

        if (mail == null || mail.isBlank() || password == null || password.isBlank()) {
            req.setAttribute("error", "メールアドレスとパスワードを入力してください");
            req.getRequestDispatcher("/login.jsp").forward(req, res);
            return;
        }

        String url = "jdbc:oracle:thin:@localhost:1521:orcl";
        String dbUser = "info";
        String dbPass = "pro";

        String sql = "SELECT USER_ID, USERNAME, USER_MAIL FROM USERS WHERE USER_MAIL = ? AND USER_PASS = ?";

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            try (Connection conn = DriverManager.getConnection(url, dbUser, dbPass);
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, mail);
                ps.setString(2, password);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        HttpSession session = req.getSession();

                        session.setAttribute("userId", rs.getLong("USER_ID"));
                        session.setAttribute("mail", rs.getString("USER_MAIL"));
                        session.setAttribute("username", rs.getString("USERNAME")); // ←ここが大事

                        res.sendRedirect(req.getContextPath() + "/timeline");
                    } else {
                        req.setAttribute("error", "メールアドレスまたはパスワードが正しくありません");
                        req.getRequestDispatcher("/login.jsp").forward(req, res);
                    }
                }
            }

        } catch (Exception e) {
            req.setAttribute("error", "サーバーエラーが発生しました: " + e.getMessage());
            req.getRequestDispatcher("/login.jsp").forward(req, res);
        }
    }
}

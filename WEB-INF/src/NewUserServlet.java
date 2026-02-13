import java.io.IOException;
import java.sql.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class NewUserServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String mail = req.getParameter("mail");
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        // 入力チェック、メール、名前、パスワードが入力されているか
        if (mail == null || mail.isBlank() ||
            username == null || username.isBlank() ||
            password == null || password.isBlank()) {

            req.setAttribute("error", "ユーザー名・メール・パスワードを入力してください");
            req.getRequestDispatcher("/newUser.jsp").forward(req, res);
            return;
        }

        String url = "jdbc:oracle:thin:@localhost:1521:orcl";
        String dbUser = "info";
        String dbPass = "pro";

        long newUserId = -1;

         try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            try (Connection conn = DriverManager.getConnection(url, dbUser, dbPass)) {
                //IDの採番
                String seqSql = "SELECT SEQ_USERS.NEXTVAL FROM DUAL";

                try (PreparedStatement ps = conn.prepareStatement(seqSql);
                     ResultSet rs = ps.executeQuery()) {

                    rs.next();
                    newUserId = rs.getLong(1);
                }

                //insert文の実行
                String insertSql =
                        "INSERT INTO USERS (USER_ID, USERNAME, USER_MAIL, USER_PASS) " +
                        "VALUES (?, ?, ?, ?)";

                try (PreparedStatement ps = conn.prepareStatement(insertSql)) {

                    ps.setLong(1, newUserId);
                    ps.setString(2, username);
                    ps.setString(3, mail);
                    ps.setString(4, password);

                    ps.executeUpdate();
                }

                //sessionによる登録後の自動ログイン
                HttpSession session = req.getSession();
                session.setAttribute("userId", newUserId);
                session.setAttribute("username", username);

                //timelineに飛ばす
                res.sendRedirect(req.getContextPath() + "/timeline");
            }

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "登録失敗（重複やDBエラー）");
            req.getRequestDispatcher("/newUser.jsp").forward(req, res);
        }
    }
}
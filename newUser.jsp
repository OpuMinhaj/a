<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>新規登録</title>
        <link rel="stylesheet" href="css/style.css">
    </head>

    <body>
        <div class="center-page">
            <div class="app-logo">Yo!</div>
            <div class="app-subtitle">今の気持ちをシェアしよう！</div>
            
            <div class="card register-card"></div>
                
                <h2 class="card-title">新規登録</h2>
                    <form action="${pageContext.request.contextPath}/newUser" method="post">
                        メールアドレス:<input name="mail"><br>
                        ユーザー名：<input name="username"><br>
                        パスワード：<input type="password" name="password"><br>
                        <button type="submit" class="btn-primary big">登録する</button>
                    </form>

                    <p class="link-text">
                        すでにアカウントをお持ちの方は
                        <a href="login.jsp">ログイン</a>
                    </p>
            </div>
        </div>
    </body>
</html>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <!DOCTYPE html>
    <html lang="ja">

    <head>
        <meta charset="UTF-8">
        <title>Yo! ログイン</title>
        <link rel="stylesheet" href="css/style.css">
    </head>

    <body>

    <div class="center-page">
        <!-- app logo -->
        <div class="app-logo">Yo!</div>
        <div class="app-subtitle">今の気持ちをシェアしよう！！</div>
        <!-- Login Card -->
        <div class="card login-card"></div>
                <h2 class="card-title">ログイン</h2>
                

            <p style="color:red">${error}</p>

            <form action="login" method="post">
                メールアドレス: <input name="mail" placeholder="メールアドレス" required><br>
                パスワード: <input type="password" name="password" placeholder="パスワード" required><br>
                <button input type="submit" class="btn-primary big" value="ログイン">ログイン</button>
            </form>

            <p class="link-text">
                <form action="newUser" method="post">
                    アカウントをお持ちでない方は
                    <a href="newUser.jsp">新規登録</a>
                </form>
            </p>
        </div>
    </div>

</body>
</html>
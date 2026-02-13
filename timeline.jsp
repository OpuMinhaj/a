<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="ja">
<head>
  <meta charset="UTF-8" />
  <title>Yo! タイムライン</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css" />
</head>
<body>

<div class="layout">

  <aside class="left">
    <div class="brand">Yo!</div>
    <nav class="nav">
      <a class="nav-item is-active" href="timeline">ホーム</a>
      <a class="nav-item is-active" href="profile">プロフィール</a>
    </nav>
    <div class="me">
      <div class="me-name">${sessionScope.username}</div>
    </div>
  </aside>

  <main class="center">
    <div class="center-header">
      <h1>ホーム</h1>
    </div>

    <c:if test="${not empty error}">
      <div class="error"><c:out value="${error}" /></div>
    </c:if>

    <section class="composer">
      <!-- 例：@WebServlet("/post") の場合 -->
      <form class="composer-form" action="${pageContext.request.contextPath}/post" method="post">
        <textarea name="content" rows="3" placeholder="いまどうしてる？"></textarea>
        <div class="composer-actions">
          <button class="btn-primary" type="submit">Yo!する</button>
        </div>
      </form>
    </section>

    <section class="feed">
      <c:forEach var="post" items="${postList}">
        <article class="post">
          <div class="post-body">
            <div class="post-head">
              <!-- Post が getUsername() なら username -->
              <span class="name"><c:out value="${post.username}" /></span>
              <span class="time"><c:out value="${post.createdAt}" /></span>
            </div>
            <div class="post-text"><c:out value="${post.content}" /></div>
          </div>
        </article>
      </c:forEach>
    </section>

  </main>

  <aside class="right">
    <div class="card">
      <div class="card-title">検索（仮）</div>
      <input class="search" placeholder="検索" />
    </div>
  </aside>

</div>
</body>
</html>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c"  uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<!DOCTYPE html>
<html lang="ja">
<head>
  <meta charset="UTF-8" />
  <title>プロフィール</title>
  <link rel="stylesheet" href="css/profile.css">
</head>
<body>

<!-- 未ログインならログインへ -->
<c:if test="${empty sessionScope.userId}">
  <c:redirect url="login.jsp" />
</c:if>

<div class="profile-wrap">
  <div class="profile-center">

    <!-- 上部ヘッダー -->
    <div class="profile-header">
      <a class="profile-back" href="timeline">←</a>
      <div class="profile-title">
        <h1><c:out value="${username}" /></h1>
        <div class="sub">プロフィール</div>
      </div>
    </div>

    <!-- バナー + アバター -->
    <div class="profile-hero">
      <div class="profile-banner"></div>

      <div class="profile-avatar">
        <c:out value="${fn:substring(username, 0, 1)}" />
      </div>

      <div class="profile-actions">
        <a class="btn-ghost" href="timeline" style="text-decoration:none;">ホームへ</a>
      </div>
    </div>

    <!-- 本文 -->
    <div class="profile-body">
      <h2 class="profile-name"><c:out value="${username}" /></h2>

      <div class="profile-meta">
        <span><c:out value="${mail}" /></span>
      </div>

      <!-- 自己紹介（表示） -->
       <!-- bioは書けるけど更新されない,今度直す -->
      <div class="profile-bio">
        <c:choose>
          <c:when test="${empty bio}">
            <span style="color: var(--muted);">自己紹介が未設定です</span>
          </c:when>
          <c:otherwise>
            <c:out value="${bio}" />
          </c:otherwise>
        </c:choose>
      </div>

      <!-- 自己紹介（編集） -->
      <div class="profile-edit">
        <form action="ProfileEditServlet" method="post">
          <textarea name="bio" maxlength="160" placeholder="自己紹介（160文字まで）"><c:out value="${bio}" /></textarea>

          <div class="profile-edit-actions">
            <span class="char-count">最大160文字</span>
            <button class="btn-primary" type="submit">更新</button>
          </div>
        </form>
      </div>

      <!-- タブ（仮） -->
      <div class="profile-tabs">
        <div class="profile-tab is-active">投稿</div>
        <div class="profile-tab">いいね（仮）</div>
      </div>

      <!-- 投稿一覧 -->
       <!-- 投稿をDBからとってくる -->
      <div class="profile-feed">
        <c:if test="${empty myPosts}">
          <div style="padding: 16px; color: var(--muted);">投稿がまだありません</div>
        </c:if>

        <c:forEach var="post" items="${myPosts}">
          <article class="post">
            <div class="post-body">
              <div class="post-head">
                <span class="name"><c:out value="${post.userName}" /></span>
                <span class="time"><c:out value="${post.createdAt}" /></span>
              </div>
              <div class="post-text"><c:out value="${post.content}" /></div>
            </div>
          </article>
        </c:forEach>
      </div>

    </div>
  </div>
</div>

</body>
</html>

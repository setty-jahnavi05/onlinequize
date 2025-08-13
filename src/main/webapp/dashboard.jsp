<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
  <title>Dashboard - Online Quiz</title>
  <link rel="stylesheet" href="css/style.css" />
</head>
<body>
<div class="header">
  <div class="brand">Online Quiz</div>
  <div class="nav">
    <a href="LeaderboardServlet">Leaderboard</a>
    <a href="logout">Logout</a>
  </div>
</div>

<div class="container">
  <div class="card">
    <h2>Welcome, <c:out value="${sessionScope.user.username}" /></h2>
    <p>Select a subject to start the quiz:</p>

    <div class="subject-list">
      <c:forEach var="subject" items="${subjects}">
        <a href="QuizServlet?subjectId=${subject.id}">${subject.name}</a>
      </c:forEach>
      <c:if test="${empty subjects}">
        <div>No subjects available.</div>
      </c:if>
    </div>
  </div>
</div>

<div class="footer">© Online Quiz</div>
</body>
</html>

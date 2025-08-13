<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
  <title>Leaderboard</title>
  <link rel="stylesheet" href="css/style.css" />
</head>
<body>
<div class="header">
  <div class="brand">Online Quiz</div>
  <div class="nav">
    <a href="dashboard">Dashboard</a>
    <a href="logout">Logout</a>
  </div>
</div>

<div class="container">
  <div class="card">
    <h2>Top Scores</h2>

    <c:if test="${empty leaderboard}">
      <p>No scores available yet.</p>
    </c:if>

    <c:if test="${not empty leaderboard}">
      <table class="table">
        <thead>
          <tr>
            <th>Rank</th>
            <th>Username</th>
            <th>Subject</th>
            <th>Score</th>
          </tr>
        </thead>
        <tbody>
          <c:forEach var="e" items="${leaderboard}" varStatus="st">
            <tr>
              <td>${st.index + 1}</td>
              <td><c:out value="${e.username}" /></td>
              <td><c:out value="${e.subject}" /></td>
              <td><c:out value="${e.score}" /></td>
            </tr>
          </c:forEach>
        </tbody>
      </table>
    </c:if>

  </div>
</div>
</body>
</html>

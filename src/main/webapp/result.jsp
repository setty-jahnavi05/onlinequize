<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
  <title>Result</title>
  <link rel="stylesheet" href="css/style.css" />
  <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
</head>
<body>
<div class="header">
  <div class="brand">Online Quiz</div>
  <div class="nav">
    <a href="dashboard">Dashboard</a>
    <a href="leaderboard">Leaderboard</a>
    <a href="logout">Logout</a>
  </div>
</div>

<div class="container">
  <div class="card">
    <h2>Your Results</h2>
    <p>
      Score:
      <strong><c:out value="${score}" /></strong> /
      <c:out value="${total}" />
    </p>

    <canvas id="scoreChart" width="400" height="200"></canvas>

    <h3>Question Details</h3>
    <table class="table">
      <thead>
        <tr>
          <th>#</th>
          <th>Your Answer</th>
          <th>Status</th>
          <th>Correct Answer</th>
        </tr>
      </thead>
      <tbody>
        <c:forEach var="res" items="${results}" varStatus="st">
          <tr>
            <td><c:out value="${st.index + 1}" /></td>
            <td>
              <c:choose>
                <c:when test="${res.userAnswer == 'Not Answered'}">Not Answered</c:when>
                <c:otherwise><c:out value="${res.userAnswer}" /></c:otherwise>
              </c:choose>
            </td>
            <td>
              <c:choose>
                <c:when test="${res.correct}">✅ Correct</c:when>
                <c:otherwise>❌ Incorrect</c:otherwise>
              </c:choose>
            </td>
            <td><c:out value="${res.question.answer}" /></td>
          </tr>
        </c:forEach>
      </tbody>
    </table>

    <div style="margin-top:18px;">
      <a class="btn" href="leaderboard">View Leaderboard</a>
      <a class="btn secondary" href="dashboard">Back to Dashboard</a>
    </div>
  </div>
</div>

<script>
  const score = parseInt('${score}', 10) || 0;
  const total = parseInt('${total}', 10) || 0;
  const wrong = total - score;

  const ctx = document.getElementById('scoreChart').getContext('2d');
  new Chart(ctx, {
    type: 'pie',
    data: {
      labels: ['Correct', 'Incorrect'],
      datasets: [{
        data: [score, wrong],
        backgroundColor: ['#2b6ef6', '#ff6b6b']
      }]
    },
    options: { responsive: true }
  });
</script>
</body>
</html>

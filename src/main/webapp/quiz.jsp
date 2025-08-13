<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
  <title>Quiz - ${subject}</title>
  <link rel="stylesheet" href="css/style.css" />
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
    <h2>Quiz: ${subject}</h2>
    <form action="result" method="post">
      <input type="hidden" name="subjectId" value="${param.subjectId}" />

      <c:forEach var="q" items="${questions}" varStatus="st">
        <div class="quiz-question">
          <p><strong>Q${st.index + 1}:</strong> ${q.questionText}</p>

          <div class="options">
            <label>
              <input type="radio" name="question_${q.id}" value="A" required />
              A. ${q.optionA}
            </label>
            <label>
              <input type="radio" name="question_${q.id}" value="B" />
              B. ${q.optionB}
            </label>
            <label>
              <input type="radio" name="question_${q.id}" value="C" />
              C. ${q.optionC}
            </label>
            <label>
              <input type="radio" name="question_${q.id}" value="D" />
              D. ${q.optionD}
            </label>
          </div>
        </div>
      </c:forEach>

      <button class="btn" type="submit">Submit Quiz</button>
    </form>
  </div>
</div>

<div class="footer"></div>
</body>
</html>

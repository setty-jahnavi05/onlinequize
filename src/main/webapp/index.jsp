<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Login - Online Quiz</title>
    <link rel="stylesheet" href="css/style.css" />
</head>
<body>
<div class="header">
    <div class="brand">Online Quiz</div>
    <div class="nav"><a href="index.jsp">Home</a></div>
</div>

<div class="container">
  <div class="card" style="max-width:480px;margin:auto;">
    <h2>Login</h2>
    <form action="LoginServlet" method="post">
      <div style="margin-bottom:12px;">
        <label>Username</label><br/>
        <input name="username" required style="width:100%;padding:10px;border-radius:8px;border:1px solid #e5e7eb;" />
      </div>
      <div style="margin-bottom:12px;">
        <label>Password</label><br/>
        <input type="password" name="password" required style="width:100%;padding:10px;border-radius:8px;border:1px solid #e5e7eb;" />
      </div>
      <button class="btn" type="submit">Login</button>
      <c:if test="${not empty error}">
         <div style="color:#b91c1c;margin-top:12px;">${error}</div>
      </c:if>
    </form>
  </div>
</div>

<div class="footer">Built with ❤️ — Online Quiz</div>
</body>
</html>

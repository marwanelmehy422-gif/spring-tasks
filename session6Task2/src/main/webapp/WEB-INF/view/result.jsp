<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Result</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/bootstrap.min.css"/>
</head>
<body>
<div class="container mt-5" style="max-width: 600px;">
    <div class="alert alert-success">Data submitted successfully</div>

    <ul class="list-group">
        <li class="list-group-item">Username: ${user.username}</li>
        <li class="list-group-item">Country: ${user.country}</li>
        <li class="list-group-item">Language: ${user.programmingLanguage}</li>
        <li class="list-group-item">Operating Systems: ${user.operatingSystems}</li>
    </ul>
</div>
</body>
</html>
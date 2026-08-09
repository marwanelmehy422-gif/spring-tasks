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
        <li class="list-group-item">First Name: ${user.firstName}</li>
        <li class="list-group-item">Last Name: ${user.lastName}</li>
        <li class="list-group-item">Email: ${user.email}</li>
        <li class="list-group-item">Date of Birth: ${user.dateOfBirth}</li>
        <li class="list-group-item">City: ${user.city}</li>
    </ul>
</div>
</body>
</html>
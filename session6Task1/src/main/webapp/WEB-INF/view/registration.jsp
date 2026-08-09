<!--<%@ page contentType="text/html;charset=UTF-8" language="java" %>-->
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html xmlns:form="http://www.w3.org/1999/xhtml">
<head>
    <title>User Registration</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/bootstrap.min.css"/>
</head>
<body>
<div class="container mt-5" style="max-width: 600px;">
    <h1 class="text-center mb-4">User Registration</h1>

    <form:form modelAttribute="user" action="Done" >
        <div class="mb-3">
            <label class="form-label">First Name</label>
            <form:input path="firstName" cssClass="form-control" placeholder="Enter first name"/>
        </div>

        <div class="mb-3">
            <label class="form-label">Last Name</label>
            <form:input path="lastName" cssClass="form-control" placeholder="Enter last name"/>
        </div>

        <div class="mb-3">
            <label class="form-label">Email Address</label>
            <form:input path="email" cssClass="form-control" placeholder="Enter email"/>
        </div>

        <div class="mb-3">
            <label class="form-label">Date of Birth</label>
            <form:input path="dateOfBirth" cssClass="form-control" placeholder="DD-MM-YYYY"/>
        </div>

        <div class="mb-4">
            <label class="form-label">City</label>
            <form:input path="city" cssClass="form-control" placeholder="Enter city"/>
        </div>

        <button type="submit" class="btn btn-primary">Submit</button>
    </form:form>
</div>
</body>
</html>
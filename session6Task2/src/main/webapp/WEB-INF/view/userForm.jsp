<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html xmlns:form="http://www.w3.org/1999/xhtml">
<head>
    <title>User Form</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/bootstrap.min.css"/>
    <style>
        body { background-color: #f3f0fa; }
        .form-card { max-width: 550px; margin: 60px auto; padding: 30px;
            background: white; border-radius: 8px; box-shadow: 0 0 15px rgba(0,0,0,0.05); }
    </style>
</head>
<body>
<div class="form-card">
    <h2 class="text-center mb-4">User Form</h2>

    <form:form modelAttribute="user" action="userForm" method="post">

        <div class="mb-3">
            <form:input path="username" cssClass="form-control" placeholder="Username"/>
        </div>

        <div class="mb-3">
            <form:password path="password" cssClass="form-control" placeholder="Password"/>
        </div>

        <div class="mb-3">
            <form:select path="country" cssClass="form-select">
                <form:option value="Egypt" label="Egypt"/>
                <form:option value="Brazil" label="Brazil"/>
                <form:option value="Saudia Arabia" label="KSA"/>
            </form:select>
        </div>

        <div class="mb-3">
            <label class="form-label d-block">Preferred Programming Language</label>

            <div class="form-check form-check-inline">
                <form:radiobutton path="programmingLanguage" value="Java" cssClass="form-check-input" id="langJava"/>
                <label class="form-check-label" for="langJava">Java</label>
            </div>

            <div class="form-check form-check-inline">
                <form:radiobutton path="programmingLanguage" value="C#" cssClass="form-check-input" id="langCSharp"/>
                <label class="form-check-label" for="langCSharp">C#</label>
            </div>

            <div class="form-check form-check-inline">
                <form:radiobutton path="programmingLanguage" value="PHP" cssClass="form-check-input" id="langPHP"/>
                <label class="form-check-label" for="langPHP">PHP</label>
            </div>

            <div class="form-check form-check-inline">
                <form:radiobutton path="programmingLanguage" value="Ruby" cssClass="form-check-input" id="langRuby"/>
                <label class="form-check-label" for="langRuby">Ruby</label>
            </div>
        </div>

        <div class="mb-4">
            <label class="form-label d-block">Preferred Operating System</label>

            <div class="form-check form-check-inline">
                <form:checkbox path="operatingSystems" value="Linux" cssClass="form-check-input" id="osLinux"/>
                <label class="form-check-label" for="osLinux">Linux</label>
            </div>

            <div class="form-check form-check-inline">
                <form:checkbox path="operatingSystems" value="Mac OS" cssClass="form-check-input" id="osMac"/>
                <label class="form-check-label" for="osMac">Mac OS</label>
            </div>

            <div class="form-check form-check-inline">
                <form:checkbox path="operatingSystems" value="MS Windows" cssClass="form-check-input" id="osWindows"/>
                <label class="form-check-label" for="osWindows">MS Windows</label>
            </div>
        </div>

        <button type="submit" class="btn btn-danger w-100">Submit</button>

    </form:form>
</div>
</body>
</html>
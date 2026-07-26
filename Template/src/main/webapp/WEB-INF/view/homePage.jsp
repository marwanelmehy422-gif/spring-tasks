<html>
<head>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/resources/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-5" style="max-width: 400px;">
    <form action="resultPage">
        <div class="mb-3">
            <input type="text" class="form-control" placeholder="year" name="yearField">
        </div>
        <div class="mb-3">
            <input type="text" class="form-control" placeholder="month" name="monthField">
        </div>
        <div class="mb-3">
            <input type="text" class="form-control" placeholder="day" name="dayField">
        </div>
        <input type="submit" class="btn btn-outline-danger">
    </form>
</div>
</body>
</html>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Page Not Found</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/styles.css">
</head>

<body>

<div class="page-container">

    <main class="content-card">

        <h1>Page Not Found</h1>

        <p>
            The page you requested could not be found.
        </p>

        <a class="button"
           href="${pageContext.request.contextPath}/">
            Return Home
        </a>

    </main>

</div>

</body>
</html>
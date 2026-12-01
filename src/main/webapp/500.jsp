<%@ page contentType="text/html;charset=UTF-8"
         language="java"
         isErrorPage="true" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Application Error</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/styles.css">
</head>

<body>

<div class="page-container">

    <main class="content-card">

        <h1>Something Went Wrong</h1>

        <p>
            Task Tracker could not complete that request.
            Please return to the home page and try again.
        </p>

        <a class="button"
           href="${pageContext.request.contextPath}/">
            Return Home
        </a>

    </main>

</div>

</body>
</html>
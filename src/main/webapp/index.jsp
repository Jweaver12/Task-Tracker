<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Task Tracker</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/styles.css">
</head>

<body>

<div class="page-container">

    <header class="site-header">
        <h1>Task Tracker</h1>
        <p>Keep your work organized in one place.</p>
    </header>

    <main class="content-card">

        <c:choose>

            <c:when test="${not empty sessionScope.user}">

                <h2>
                    Welcome,
                    <c:out value="${sessionScope.user.username}"/>
                </h2>

                <p>
                    Use the options below to manage your tasks,
                    projects, and categories.
                </p>

                <div class="nav-grid">

                    <a class="nav-card"
                       href="${pageContext.request.contextPath}/tasks">
                        Tasks
                    </a>

                    <a class="nav-card"
                       href="${pageContext.request.contextPath}/projects">
                        Projects
                    </a>

                    <a class="nav-card"
                       href="${pageContext.request.contextPath}/categories">
                        Categories
                    </a>

                    <a class="nav-card"
                       href="${pageContext.request.contextPath}/holidays">
                        US Holidays
                    </a>

                </div>

                <p class="top-spacing">
                    <a class="button secondary"
                       href="${pageContext.request.contextPath}/logout">
                        Log Out
                    </a>
                </p>

            </c:when>

            <c:otherwise>

                <h2>Welcome</h2>

                <p>
                    Sign in to view and manage your personal tasks.
                </p>

                <a class="button"
                   href="${pageContext.request.contextPath}/logIn">
                    Log In
                </a>

            </c:otherwise>

        </c:choose>

    </main>

</div>

</body>
</html>
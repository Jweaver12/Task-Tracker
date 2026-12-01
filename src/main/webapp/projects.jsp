<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Task Tracker - Projects</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/styles.css">
</head>

<body>

<div class="page-container">

    <header class="site-header">

        <h1>My Projects</h1>

        <nav>
            <a href="${pageContext.request.contextPath}/">
                Home
            </a>

            <a href="${pageContext.request.contextPath}/tasks">
                Tasks
            </a>

            <a href="${pageContext.request.contextPath}/categories">
                Categories
            </a>
        </nav>

    </header>

    <main>

        <section class="content-card form-card">

            <h2>Create Project</h2>

            <c:if test="${not empty error}">

                <div class="error-message">
                    <c:out value="${error}"/>
                </div>

            </c:if>

            <form method="post"
                  action="${pageContext.request.contextPath}/projects">

                <label for="name">
                    Project Name
                </label>

                <input type="text"
                       id="name"
                       name="name"
                       maxlength="100"
                       required>

                <button type="submit"
                        class="button">
                    Add Project
                </button>

            </form>

        </section>

        <section class="content-card top-spacing">

            <h2>Your Projects</h2>

            <c:choose>

                <c:when test="${not empty sessionScope.user.projects}">

                    <div class="simple-list">

                        <c:forEach var="project"
                                   items="${sessionScope.user.projects}">

                            <div class="list-card">

                                <strong>
                                    <c:out value="${project.name}"/>
                                </strong>

                            </div>

                        </c:forEach>

                    </div>

                </c:when>

                <c:otherwise>

                    <p>
                        You have not created any projects yet.
                    </p>

                </c:otherwise>

            </c:choose>

        </section>

    </main>

</div>

</body>
</html>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Task Tracker - Categories</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/styles.css">
</head>

<body>

<div class="page-container">

    <header class="site-header">

        <h1>Categories</h1>

        <nav>
            <a href="${pageContext.request.contextPath}/">
                Home
            </a>

            <a href="${pageContext.request.contextPath}/tasks">
                Tasks
            </a>

            <a href="${pageContext.request.contextPath}/projects">
                Projects
            </a>
        </nav>

    </header>

    <main>

        <section class="content-card form-card">

            <h2>Create Category</h2>

            <c:if test="${not empty error}">

                <div class="error-message">
                    <c:out value="${error}"/>
                </div>

            </c:if>

            <form method="post"
                  action="${pageContext.request.contextPath}/categories">

                <label for="name">
                    Category Name
                </label>

                <input type="text"
                       id="name"
                       name="name"
                       maxlength="100"
                       required>

                <button type="submit"
                        class="button">
                    Add Category
                </button>

            </form>

        </section>

        <section class="content-card top-spacing">

            <h2>Available Categories</h2>

            <c:choose>

                <c:when test="${not empty categories}">

                    <div class="simple-list">

                        <c:forEach var="category"
                                   items="${categories}">

                            <div class="list-card">

                                <c:out value="${category.name}"/>

                            </div>

                        </c:forEach>

                    </div>

                </c:when>

                <c:otherwise>

                    <p>No categories are available yet.</p>

                </c:otherwise>

            </c:choose>

        </section>

    </main>

</div>

</body>
</html>
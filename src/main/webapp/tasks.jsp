<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Task Tracker - Tasks</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/styles.css">
</head>

<body>

<div class="page-container">

    <header class="site-header">
        <div>
            <h1>My Tasks</h1>
            <p>
                Signed in as
                <c:out value="${sessionScope.user.username}"/>
            </p>
        </div>

        <nav>
            <a href="${pageContext.request.contextPath}/">Home</a>
            <a href="${pageContext.request.contextPath}/projects">Projects</a>
            <a href="${pageContext.request.contextPath}/categories">Categories</a>
            <a href="${pageContext.request.contextPath}/holidays">Holidays</a>
            <a href="${pageContext.request.contextPath}/logout">Log Out</a>
        </nav>
    </header>

    <main>

        <c:if test="${not empty taskError}">
            <div class="error-message">
                <c:out value="${taskError}"/>
            </div>
        </c:if>

        <c:if test="${holidayWarningError}">
            <div class="notice">
                Tasks are available, but holiday warnings are
                temporarily unavailable.
            </div>
        </c:if>

        <div class="toolbar">
            <h2>Active Tasks</h2>

            <a class="button"
               href="${pageContext.request.contextPath}/taskForm">
                Add Task
            </a>
        </div>

        <c:choose>
            <c:when test="${hasActiveTasks}">
                <div class="task-grid">

                    <c:forEach var="task"
                               items="${sessionScope.user.tasks}">

                        <c:if test="${not task.completed}">
                            <%@ include file="/WEB-INF/jspf/task-card.jspf" %>
                        </c:if>

                    </c:forEach>

                </div>
            </c:when>

            <c:otherwise>
                <div class="empty-state">
                    <p>You do not have any active tasks.</p>

                    <a class="button"
                       href="${pageContext.request.contextPath}/taskForm">
                        Create Your First Task
                    </a>
                </div>
            </c:otherwise>
        </c:choose>

        <section class="top-spacing">
            <h2>Completed Tasks</h2>

            <c:choose>
                <c:when test="${hasCompletedTasks}">
                    <div class="task-grid">

                        <c:forEach var="task"
                                   items="${sessionScope.user.tasks}">

                            <c:if test="${task.completed}">
                                <%@ include file="/WEB-INF/jspf/task-card.jspf" %>
                            </c:if>

                        </c:forEach>

                    </div>
                </c:when>

                <c:otherwise>
                    <p>No completed tasks yet.</p>
                </c:otherwise>
            </c:choose>
        </section>

    </main>

</div>

</body>
</html>
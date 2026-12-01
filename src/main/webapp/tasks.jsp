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
            <a href="${pageContext.request.contextPath}/">
                Home
            </a>

            <a href="${pageContext.request.contextPath}/projects">
                Projects
            </a>

            <a href="${pageContext.request.contextPath}/categories">
                Categories
            </a>

            <a href="${pageContext.request.contextPath}/holidays">
                Holidays
            </a>

            <a href="${pageContext.request.contextPath}/logout">
                Log Out
            </a>
        </nav>

    </header>

    <main>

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

                            <section class="task-card">

                                <h3>
                                    <c:out value="${task.name}"/>
                                </h3>

                                <p>
                                    <c:out value="${task.description}"/>
                                </p>

                                <p>
                                    <strong>Due:</strong>
                                    <c:out value="${task.dueDate}"/>
                                </p>

                                <p>
                                    <strong>Project:</strong>
                                    <c:out value="${task.project.name}"/>
                                </p>

                                <p>
                                    <strong>Category:</strong>
                                    <c:out value="${task.category.name}"/>
                                </p>

                                <div class="action-row">

                                    <a class="button small"
                                       href="${pageContext.request.contextPath}/taskForm?id=${task.id}">
                                        Edit
                                    </a>

                                    <form method="post"
                                          action="${pageContext.request.contextPath}/toggleTask">

                                        <input type="hidden"
                                               name="id"
                                               value="${task.id}">

                                        <button type="submit"
                                                class="button small secondary">
                                            Complete
                                        </button>

                                    </form>

                                    <form method="post"
                                          action="${pageContext.request.contextPath}/deleteTask"
                                          onsubmit="return confirm('Delete this task?');">

                                        <input type="hidden"
                                               name="id"
                                               value="${task.id}">

                                        <button type="submit"
                                                class="button small danger">
                                            Delete
                                        </button>

                                    </form>

                                </div>

                            </section>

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

                                <section class="task-card completed">

                                    <h3>
                                        <c:out value="${task.name}"/>
                                    </h3>

                                    <p>
                                        <c:out value="${task.description}"/>
                                    </p>

                                    <p>
                                        <strong>Due:</strong>
                                        <c:out value="${task.dueDate}"/>
                                    </p>

                                    <p>
                                        <strong>Project:</strong>
                                        <c:out value="${task.project.name}"/>
                                    </p>

                                    <p>
                                        <strong>Category:</strong>
                                        <c:out value="${task.category.name}"/>
                                    </p>

                                    <div class="action-row">

                                        <form method="post"
                                              action="${pageContext.request.contextPath}/toggleTask">

                                            <input type="hidden"
                                                   name="id"
                                                   value="${task.id}">

                                            <button type="submit"
                                                    class="button small secondary">
                                                Reopen
                                            </button>

                                        </form>

                                        <form method="post"
                                              action="${pageContext.request.contextPath}/deleteTask"
                                              onsubmit="return confirm('Delete this task?');">

                                            <input type="hidden"
                                                   name="id"
                                                   value="${task.id}">

                                            <button type="submit"
                                                    class="button small danger">
                                                Delete
                                            </button>

                                        </form>

                                    </div>

                                </section>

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
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">

    <c:choose>
        <c:when test="${not empty task}">
            <title>Edit Task</title>
        </c:when>

        <c:otherwise>
            <title>Add Task</title>
        </c:otherwise>
    </c:choose>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/styles.css">
</head>

<body>

<div class="page-container">

    <header class="site-header">

        <c:choose>

            <c:when test="${not empty task}">
                <h1>Edit Task</h1>
            </c:when>

            <c:otherwise>
                <h1>Add Task</h1>
            </c:otherwise>

        </c:choose>

        <nav>
            <a href="${pageContext.request.contextPath}/tasks">
                Back to Tasks
            </a>
        </nav>

    </header>

    <main class="content-card form-card">

        <c:if test="${not empty error}">
            <div class="error-message">
                <c:out value="${error}"/>
            </div>
        </c:if>

        <c:if test="${empty sessionScope.user.projects}">

            <div class="notice">

                <p>
                    You need at least one project before
                    creating a task.
                </p>

                <a href="${pageContext.request.contextPath}/projects">
                    Create a Project
                </a>

            </div>

        </c:if>

        <form method="post"
              action="${pageContext.request.contextPath}/taskForm">

            <c:if test="${not empty task}">

                <input type="hidden"
                       name="id"
                       value="${task.id}">

            </c:if>

            <label for="name">
                Task Name
            </label>

            <input type="text"
                   id="name"
                   name="name"
                   value="${task.name}"
                   maxlength="100"
                   required>

            <label for="description">
                Description
            </label>

            <textarea id="description"
                      name="description"
                      rows="5"><c:out value="${task.description}"/></textarea>

            <label for="dueDate">
                Due Date
            </label>

            <input type="date"
                   id="dueDate"
                   name="dueDate"
                   value="${task.dueDate}"
                   required>

            <label for="projectId">
                Project
            </label>

            <select id="projectId"
                    name="projectId"
                    required>

                <option value="">
                    Select a project
                </option>

                <c:forEach var="project"
                           items="${sessionScope.user.projects}">

                    <c:choose>

                        <c:when test="${not empty task
                                and task.project.id == project.id}">

                            <option value="${project.id}"
                                    selected>
                                <c:out value="${project.name}"/>
                            </option>

                        </c:when>

                        <c:otherwise>

                            <option value="${project.id}">
                                <c:out value="${project.name}"/>
                            </option>

                        </c:otherwise>

                    </c:choose>

                </c:forEach>

            </select>

            <label for="categoryId">
                Category
            </label>

            <select id="categoryId"
                    name="categoryId"
                    required>

                <option value="">
                    Select a category
                </option>

                <c:forEach var="category"
                           items="${categories}">

                    <c:choose>

                        <c:when test="${not empty task
                                and task.category.id == category.id}">

                            <option value="${category.id}"
                                    selected>
                                <c:out value="${category.name}"/>
                            </option>

                        </c:when>

                        <c:otherwise>

                            <option value="${category.id}">
                                <c:out value="${category.name}"/>
                            </option>

                        </c:otherwise>

                    </c:choose>

                </c:forEach>

            </select>

            <div class="action-row top-spacing">

                <button type="submit"
                        class="button">
                    Save Task
                </button>

                <a class="button secondary"
                   href="${pageContext.request.contextPath}/tasks">
                    Cancel
                </a>

            </div>

        </form>

    </main>

</div>

</body>
</html>
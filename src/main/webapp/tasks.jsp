<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Task Tracker - Tasks</title>
</head>

<body>

<h2>Tasks</h2>

<table>
    <tr>
        <th>Name</th>
        <th>Description</th>
        <th>Due Date</th>
        <th>Completed</th>
    </tr>

    <c:forEach var="task" items="${tasks}">
        <tr>
            <td>${task.name}</td>
            <td>${task.description}</td>
            <td>${task.dueDate}</td>
            <td>${task.completed}</td>
        </tr>
    </c:forEach>
</table>

</body>
</html>
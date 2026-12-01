<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Task Tracker - US Holidays</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/styles.css">
</head>

<body>

<div class="page-container">

    <header class="site-header">

        <div>
            <h1>US Holidays</h1>

            <p>
                Public holidays for
                <c:out value="${year}"/>
            </p>
        </div>

        <nav>
            <a href="${pageContext.request.contextPath}/">
                Home
            </a>

            <a href="${pageContext.request.contextPath}/tasks">
                Tasks
            </a>
        </nav>

    </header>

    <main class="content-card">

        <c:if test="${not empty error}">

            <div class="error-message">
                <c:out value="${error}"/>
            </div>

        </c:if>

        <c:if test="${empty error}">

            <table>

                <thead>
                <tr>
                    <th>Date</th>
                    <th>Holiday</th>
                </tr>
                </thead>

                <tbody>

                <c:forEach var="holiday"
                           items="${holidays}">

                    <tr>

                        <td>
                            <c:out value="${holiday.date}"/>
                        </td>

                        <td>
                            <c:out value="${holiday.name}"/>
                        </td>

                    </tr>

                </c:forEach>

                </tbody>

            </table>

        </c:if>

        <p class="source-note">
            Holiday data provided by
            <a href="https://date.nager.at/"
               target="_blank"
               rel="noopener noreferrer">
                Nager.Date
            </a>.
        </p>

    </main>

</div>

</body>
</html>
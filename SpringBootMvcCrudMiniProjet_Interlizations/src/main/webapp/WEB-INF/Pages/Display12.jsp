<%@ page contentType="text/html; charset=UTF-8" language="java" %>

<!-- JSTL core taglib for looping, conditions, etc -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!-- Spring taglib for internationalization messages (i18n) -->
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>

<html>
<head>
    <!-- Page title from messages.properties -->
    <title><spring:message code="student.list.title"/></title>

    <style type="text/css">
        body {
            background-color: #000;
            color: #0ff0f0;
            font-family: "Courier New", Courier, monospace;
            text-align: center;
            padding: 20px;
        }

        h1, h3 {
            color: #0ff0f0;
            text-shadow: 0 0 5px #0ff0f0;
        }

        table {
            width: 80%;
            margin: auto;
            border-collapse: collapse;
        }

        th, td {
            border: 1px solid white;
            padding: 10px;
            text-align: center;
        }

        a {
            color: yellow;
            text-decoration: none;
        }

        a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>

    <!-- Heading from messages.properties -->
    <h1><spring:message code="student.list.heading"/></h1>

    <!-- Add button with i18n -->
    <a href="add_form.jsp">
        <spring:message code="student.save"/>
    </a>

    <!-- Student table -->
    <table>
        <thead>
            <tr>
                <th><spring:message code="student.id"/></th>
                <th><spring:message code="student.name"/></th>
                <th><spring:message code="student.course"/></th>
                <th><spring:message code="student.actions"/></th>
            </tr>
        </thead>

        <tbody>
            <!-- Looping through student list using JSTL -->
            <c:forEach var="student" items="${students}">
                <tr>
                    <td>${student.id}</td>
                    <td>${student.name}</td>
                    <td>${student.course}</td>
                    <td>
                        <a href="Student_edit?sid=${student.id}">
                            <spring:message code="student.edit"/>
                        </a> |
                        <a href="delete?sid=${student.id}" onclick="return confirm('Are you sure?')">
                            <spring:message code="student.delete"/>
                        </a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

</body>
</html>

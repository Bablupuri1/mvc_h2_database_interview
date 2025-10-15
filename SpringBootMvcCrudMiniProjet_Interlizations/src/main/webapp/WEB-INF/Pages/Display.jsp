<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>


<html>
<head>
    <title>Student List</title>
    <style type="text/css">
        body {
            background-color: #000;
            color: #00ff00;
            font-family: "Courier New", Courier, monospace;
            text-align: center;
            padding: 20px;
        }

        h1, h3 {
            color: #00ff00;
            text-shadow: 0 0 5px #00ff00;
        }

        table {
            margin: 30px auto;
            border-collapse: collapse;
            background-color: #111;
            box-shadow: 0 0 15px #00ff00;
            border: 2px solid #00ff00;
        }

        th, td {
            padding: 12px 25px;
            border: 1px solid #00ff00;
        }

        th {
            background-color: #222;
        }

        a {
            color: #00ffcc;
            text-decoration: none;
        }

        a:hover {
            text-decoration: underline;
            color: #00ff88;
        }

        .no-record {
            color: red;
            font-size: 18px;
            margin-top: 30px;
        }
    </style>
</head>
<body>

<a href="?lang=en">English</a> |
<a href="?lang=hi">हिन्दी</a>


    <h1>Student List</h1>


    <c:if test="${not empty ResultMes}">
        <h3>${ResultMes}</h3>
    </c:if>
    
     <c:if test="${not empty ResultMes1}">
        <h3>${ResultMes1}</h3>
    </c:if>

    <c:choose>
        <c:when test="${empty students}">
            <p class="no-record">No Record Found</p>
        </c:when>

        <c:otherwise>
            <table>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Course</th>
                    <th>Actions</th>
                </tr>

                <c:forEach var="student" items="${students}">
                    <tr>
                        <td>${student.id}</td>
                        <td>${student.name}</td>
                        <td>${student.course}</td>
                        <td>
                            <a href="Student_edit?sid=${student.id}">Edit</a> |
                            <a href="delete?sid=${student.id}" onclick="return confirm('Are you sure you want to delete this record?')">Delete</a>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>

</body>
</html>

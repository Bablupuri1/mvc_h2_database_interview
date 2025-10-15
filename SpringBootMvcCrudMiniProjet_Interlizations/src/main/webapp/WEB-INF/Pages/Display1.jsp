<%@ page import="java.util.*, com.example.Model.Student" %>
<html>
<head><title>Student List</title></head>
<body>
    <h2>All Students</h2>
    <%
        List<Student> students = (List<Student>) request.getAttribute("students");
        for(Student s : students) {
    %>
        <p>ID: <%= s.getId() %>, Name: <%= s.getName() %>, Course: <%= s.getCourse() %></p>
    <%
        }
    %>
</body>
</html>

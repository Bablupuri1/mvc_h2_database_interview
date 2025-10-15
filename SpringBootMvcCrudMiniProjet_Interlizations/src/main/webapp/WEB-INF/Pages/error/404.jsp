<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body><%@ page isELIgnored="false" isErrorPage="true" %>

<h1 style="color:red; text-align:center">
    404.jsp (client side internal problem try again)
</h1>

<h3 style="color:green; text-align:center">
    Internal Problem -- Try Again
</h3>

<table align="center" border="1" bgcolor="yellow">
    <tr>
        <td>Status</td>
        <td>${status}</td>
    </tr>
    <tr>
        <td>Message</td>
        <td>${message}</td>
    </tr>
    <tr>
        <td>Path</td>
        <td>${path}</td>
    </tr>
    <tr>
        <td><b>Timestamp</b></td>
        <td>${timestamp}</td>
    </tr>
</table>


</body>
</html>
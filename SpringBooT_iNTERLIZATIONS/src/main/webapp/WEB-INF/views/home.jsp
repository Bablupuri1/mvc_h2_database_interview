<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>

<html>
<head><title>Home</title></head>
<body>

<h1><spring:message code="home.welcome" /></h1>

<p><a href="display?lang=${param.lang}"><spring:message code="home.link.display" /></a></p>

<hr>

<h3>Change Language:</h3>
<ul>
    <li><a href="?lang=hi"><spring:message code="lang.hindi"/></a></li>
    <li><a href="?lang=es"><spring:message code="lang.spanish"/></a></li>
    <li><a href="?lang=en"><spring:message code="lang.english"/></a></li>
    <li><a href="?lang=bho"><spring:message code="lang.bhojpuri"/></a></li>
</ul>

</body>
</html>

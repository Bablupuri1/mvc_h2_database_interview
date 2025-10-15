<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>

<html>
<head><title>Display Page</title></head>
<body>

<h1><spring:message code="display.line1"/></h1>
<h1><spring:message code="display.line2"/></h1>
<h1><spring:message code="display.line3"/></h1>
<h1><spring:message code="display.line4"/></h1>
<h1><spring:message code="display.line5"/></h1>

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

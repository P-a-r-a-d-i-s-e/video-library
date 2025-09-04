<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<html>
    <head>
        <title>CinemaJourney</title>
    </head>
    <body>
        <%@ include file="header.jsp" %>
        <div align="center">
            <h1><fmt:message key="page.index.welcome.message"/></h1>
            <a href="${pageContext.request.contextPath}/registration"><button><fmt:message key="page.index.button.start"/></button></a>
        </div>
    </body>
</html>

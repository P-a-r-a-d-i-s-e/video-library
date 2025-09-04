<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="${sessionScope.lang != null ? sessionScope.lang : (param.lang != null ? param.lang : 'en_US')}"/>
<fmt:setBundle basename="translations"/>

<html>
    <head>
        <title>CinemaJourney</title>
    </head>
    <body>
    <div align="center">
        <span>CinemaJourney</span>
        <a href="${pageContext.request.contextPath}/movies"><fmt:message key="header.movies"/></a>
        <a href="#"><fmt:message key="header.actors.and.directors"/></a>
        <a href="#"><fmt:message key="header.online.cinema"/></a>
        <input type="text" placeholder="<fmt:message key="header.search"/>">
        <button>🔍</button>
        <form id="languageForm" action="${pageContext.request.contextPath}/locale" method="post" style="display:inline;">
            <select name="lang" onchange="document.getElementById('languageForm').submit();">
                <option value="en_US" <c:if test="${sessionScope.lang != null && sessionScope.lang == 'en_US'}">selected</c:if>>EN</option>
                <option value="ru_RU" <c:if test="${sessionScope.lang != null && sessionScope.lang == 'ru_RU'}">selected</c:if>>RU</option>
                <option value="ja_JP" <c:if test="${sessionScope.lang != null && sessionScope.lang == 'ja_JP'}">selected</c:if>>JP</option>
            </select>
        </form>
        <c:choose>
            <c:when test="${not empty sessionScope.user}">
                <form action="${pageContext.request.contextPath}/logout" method="post" style="display:inline;">
                    <button type="submit"><fmt:message key="header.logout"/></button>
                </form>
            </c:when>
            <c:otherwise>
                <a href="${pageContext.request.contextPath}/login"><fmt:message key="header.login"/></a>
            </c:otherwise>
        </c:choose>
        <c:choose>
            <c:when test="${not empty sessionScope.user && sessionScope.user.role == 'ADMIN'}">
                <a href="#"><fmt:message key="header.admin.page"/></a>
            </c:when>
        </c:choose>
    </div>
    </body>
</html>
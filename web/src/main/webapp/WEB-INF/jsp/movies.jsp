<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<html>
    <head>
        <title>CinemaJourney</title>
    </head>
    <body>
        <%@ include file="header.jsp"%>
<%--        <h2>Панель администратора</h2>--%>
<%--        <ul>--%>
<%--            <li>--%>
<%--                <a href="#">Добавить фильм</a>--%>
<%--            </li>--%>
<%--            <li>--%>
<%--                <a href="#">Добавить актёра/режиссёра</a>--%>
<%--            </li>--%>
<%--        </ul>--%>
        <form id="movieReleaseYearForm" action="${pageContext.request.contextPath}/movies" method="post" style="display:inline;">
            <label for="movieReleaseYear"><fmt:message key="movies.page.movie.release.year"/>:</label>
            <select id="movieReleaseYear" name="movieReleaseYear" onchange="document.getElementById('movieReleaseYearForm').submit();">
                <c:set var="startYear" value="1950" />
                <c:set var="endYear" value="${requestScope.currentYear}" />
                <c:forEach var="i" begin="0" end="${endYear - startYear}">
                    <option value="${endYear - i}">${endYear - i}</option>
                </c:forEach>
            </select>
        </form>
    </body>
</html>

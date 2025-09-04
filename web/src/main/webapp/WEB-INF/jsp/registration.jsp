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
        <form action="${pageContext.request.contextPath}/registration" method="post">
            <h2><fmt:message key="page.register.form.register"/></h2>
            <input type="text" name="firstName" placeholder="<fmt:message key="page.register.form.firstName"/>" required/><br>
            <input type="text" name="lastName" placeholder="<fmt:message key="page.register.form.lastName"/>" required/><br>
            <input type="email" name="email" value="${param.email}" placeholder="<fmt:message key="page.register.form.email"/>" required/><br>
            <input type="password" name="createPassword" placeholder="<fmt:message key="page.register.form.create.password"/>" required/><br>
            <input type="password" name="confirmPassword" placeholder="<fmt:message key="page.register.form.confirm.password"/>" required/><br>
            <button type="submit"><fmt:message key="page.register.form.button.register"/></button><br>
            <span><fmt:message key="page.register.form.have.account"/> <a href="${pageContext.request.contextPath}/login" id="login"><fmt:message key="page.register.form.link.login"/></a></span>
        </form>
        <c:if test="${not empty requestScope.errors}">
            <div style="color: red">
                <c:forEach var="error" items="${requestScope.errors}">
                    <span>${error.message}</span><br>
                </c:forEach>
            </div>
        </c:if>
    </div>
    </body>
</html>

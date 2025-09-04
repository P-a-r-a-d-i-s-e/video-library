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
        <form action="${pageContext.request.contextPath}/login" method="post">
            <h2><fmt:message key="page.login.form.login"/></h2>
            <input type="email" name="email" value="${param.email}" placeholder="<fmt:message key="page.login.form.email"/>" required/><br>
            <input type="password" name="password" placeholder="<fmt:message key="page.login.form.password"/>" required/><br>
            <span>
              <input type="checkbox" id="check"/>
              <label for="check"><fmt:message key="page.login.form.checkbox"/></label>
            </span>
            <a href="#"><fmt:message key="page.login.form.forgot.password"/></a><br>
            <button type="submit"><fmt:message key="page.login.form.button.login"/></button><br>
            <span><fmt:message key="page.login.form.not.account"/> <a href="${pageContext.request.contextPath}/registration" id="register"><fmt:message key="page.login.form.link.register"/></a></span>
        </form>
        <c:if test="${param.error != null}">
            <div style="color: red">
                <span><fmt:message key="page.login.error"/></span>
            </div>
        </c:if>
    </div>
    </body>
</html>

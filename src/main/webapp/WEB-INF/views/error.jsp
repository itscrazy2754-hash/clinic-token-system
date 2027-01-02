<%@ page contentType="text/html;charset=UTF-8" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<h1>Sorry, something went wrong</h1>
<%-- shows 403, 404 or 500 --%>
<p>Error code: ${requestScope['jakarta.servlet.error.status_code']}</p>
<a href="${pageContext.request.contextPath}/login.html">Go to login</a>
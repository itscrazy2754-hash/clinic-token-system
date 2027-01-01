<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<h1>Welcome, <c:out value="${sessionScope.userName}" /></h1>
<form action="${pageContext.request.contextPath}/logout" method="post">
    <button type="submit">Logout</button>
    <a href="doctors">View doctors</a>
    <a href="my-appointments">My appointments</a>
</form>
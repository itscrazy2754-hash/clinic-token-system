<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<h1>Welcome, <c:out value="${sessionScope.userName}" /></h1>
<form action="${pageContext.request.contextPath}/logout" method="post">
    <button type="submit">Logout</button>
</form>

<c:if test="${sessionScope.role == 'STAFF'}">
    <a href="queue">Today's queue</a>
</c:if>

<c:if test="${sessionScope.role == 'PATIENT'}">
    <a href="doctors">View doctors</a>
    <a href="my-appointments">My appointments</a>
    <a href="live-queue">Live queue</a>
</c:if>
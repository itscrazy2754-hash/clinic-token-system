<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<h1>My Appointments</h1>
<c:forEach var="a" items="${appointments}">
    <p>Token ${a.token}: <c:out value="${a.doctor}" />,
       ${a.date} ${a.time} (${a.status})</p>
    <c:if test="${a.status == 'BOOKED'}">             <%-- button only if cancellable --%>
    <form action="cancel" method="post">
        <input type="hidden" name="id" value="${a.id}">  <%-- which one --%>
        <button>Cancel</button>
    </form>
</c:if>
</c:forEach>
<c:if test="${empty appointments}"><p>No appointments yet.</p></c:if>
<a href="dashboard">Back</a>
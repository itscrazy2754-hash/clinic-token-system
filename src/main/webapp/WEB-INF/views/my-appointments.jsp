<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<h1>My Appointments</h1>
<c:forEach var="a" items="${appointments}">
    <p>Token ${a.token}: <c:out value="${a.doctor}" />,
       ${a.date} ${a.time} (${a.status})</p>
</c:forEach>
<c:if test="${empty appointments}"><p>No appointments yet.</p></c:if>
<a href="dashboard">Back</a>
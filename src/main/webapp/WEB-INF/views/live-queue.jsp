<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<meta http-equiv="refresh" content="30">   <%-- reload every 30 seconds --%>
<h1>Live Queue</h1>
<c:forEach var="i" items="${items}">       <%-- one block per appointment --%>
    <h3><c:out value="${i.doctor}" /></h3>
    <p>Your token: ${i.token} (${i.status})</p>
    <p>Now with doctor: ${i.serving == 0 ? 'nobody yet' : i.serving}</p>
    <p>People ahead of you: ${i.ahead}</p>
</c:forEach>
<c:if test="${empty items}"><p>No pending appointments today.</p></c:if>
<a href="dashboard">Back</a>
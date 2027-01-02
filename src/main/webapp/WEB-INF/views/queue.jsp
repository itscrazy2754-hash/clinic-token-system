<%@ page contentType="text/html;charset=UTF-8" %>      <%-- HTML with UTF-8 --%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>      <%-- enables c: tags --%>
<h1>Today's Queue</h1>
<c:forEach var="q" items="${queue}">                  <%-- repeat per appointment --%>
    <form action="queue" method="post">               <%-- sends to doPost --%>
        <c:out value="${q.doctor}" /> | Token ${q.token} |
        <c:out value="${q.patient}" /> | ${q.status}
        <input type="hidden" name="id" value="${q.id}">          <%-- which one --%>
        <input type="hidden" name="status" value="${q.status}">  <%-- its status --%>
        <c:if test="${q.status != 'DONE'}">           <%-- no button when done --%>
            <button>Next step</button>
        </c:if>
    </form>
</c:forEach>
<c:if test="${empty queue}"><p>No appointments today.</p></c:if>  <%-- empty list --%>
<a href="dashboard">Back</a>
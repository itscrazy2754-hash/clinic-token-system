<%@ page contentType="text/html;charset=UTF-8" %>      
<%@ taglib prefix="c" uri="jakarta.tags.core" %>     
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"> 
<h1>Today's Queue</h1>
<c:forEach var="q" items="${queue}">                  
    <form action="queue" method="post">               
        <c:out value="${q.doctor}" /> | Token ${q.token} |
        <c:out value="${q.patient}" /> | ${q.status}
        <input type="hidden" name="id" value="${q.id}">          
        <input type="hidden" name="status" value="${q.status}">  
        <c:if test="${q.status != 'DONE'}">           
            <button>Next step</button>
        </c:if>
    </form>
</c:forEach>
<c:if test="${empty queue}"><p>No appointments today.</p></c:if>  
<a href="dashboard">Back</a>
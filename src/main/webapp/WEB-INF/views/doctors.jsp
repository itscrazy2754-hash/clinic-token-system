<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<h1>Our Doctors</h1>
<ul>
    <c:forEach var="d" items="${doctors}">
        <li><c:out value="${d.name}" /> - <c:out value="${d.specialization}" />
            <a href="book?doctorId=${d.id}">Book</a>
        </li>
    </c:forEach>
</ul>
<a href="dashboard">Back to dashboard</a>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<h1>Book Appointment</h1>
<c:if test="${not empty param.token}">
    <h2>Booked! Your token is <c:out value="${param.token}" /></h2>
</c:if>
<p><c:out value="${message}" /></p>
<c:if test="${not empty param.doctorId}">
    <form action="book" method="post">
        <input type="hidden" name="doctorId" value="<c:out value='${param.doctorId}' />">
        Date: <input type="date" name="date" required>
        Time: <input type="time" name="time" required>
        <button type="submit">Book</button>
    </form>
</c:if>
<a href="doctors">Back to doctors</a>
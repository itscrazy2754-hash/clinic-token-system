<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<h1>Book Appointment</h1>

<c:if test="${not empty param.token}">
    <h2>Booked! Your token is <c:out value="${param.token}" /></h2>
    <a href="my-appointments">View my appointments</a>
</c:if>

<p><c:out value="${message}" /></p>

<c:if test="${not empty param.doctorId}">
    <form action="book" method="get">
        <input type="hidden" name="doctorId" value="<c:out value='${param.doctorId}' />">
        Date: <input type="date" name="date" value="<c:out value='${param.date}' />" required>
        <button>Show slots</button>
    </form>

    <c:if test="${not empty slots}">
        <form action="book" method="post">
            <input type="hidden" name="doctorId" value="<c:out value='${param.doctorId}' />">
            <input type="hidden" name="date" value="<c:out value='${param.date}' />">
            Time:
            <select name="time">
                <c:forEach var="s" items="${slots}">
                    <option value="${s}">${s}</option>
                </c:forEach>
            </select>
            <button>Book</button>
        </form>
    </c:if>

    <c:if test="${slots != null && empty slots}">
        <p>No free slots on this date.</p>
    </c:if>
</c:if>

<br><a href="doctors">Back to doctors</a>
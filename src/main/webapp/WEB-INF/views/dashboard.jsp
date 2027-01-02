<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Dashboard - Sunrise Care Clinic</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">

<div class="hero">
    <h1>Welcome, <c:out value="${sessionScope.userName}" /></h1>
    <p>What would you like to do today?</p>
</div>

<div class="features">
    <c:if test="${sessionScope.role == 'PATIENT'}">
        <a class="feature card-link" href="doctors">
            <span class="icon">🩺</span><h3>Book appointment</h3><p>Choose a doctor and time</p>
        </a>
        <a class="feature card-link" href="my-appointments">
            <span class="icon">📅</span><h3>My appointments</h3><p>View or cancel bookings</p>
        </a>
        <a class="feature card-link" href="live-queue">
            <span class="icon">⏱️</span><h3>Live queue</h3><p>See when your turn is near</p>
        </a>
    </c:if>

    <c:if test="${sessionScope.role == 'STAFF'}">
        <a class="feature card-link" href="queue">
            <span class="icon">📋</span><h3>Today's queue</h3><p>Manage patient status</p>
        </a>
    </c:if>
</div>

<form class="center" action="${pageContext.request.contextPath}/logout" method="post">
    <p><button type="submit" class="logout">Logout</button></p>
</form>
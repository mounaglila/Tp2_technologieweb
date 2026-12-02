<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<body>
    <h1>Student list</h1>

    <p>Valeur du parametre : ${param.name}</p>

    <c:if test="${empty param.name}">
        <p>Le parametre name est manquant.</p>
    </c:if>
    <c:if test="${not empty param.name}">
        <p>Nom fourni : <c:out value="${param.name}" /></p>
    </c:if>

    <p>Nombres :
        <c:forEach var="i" begin="1" end="5">
            ${i}
        </c:forEach>
    </p>

    <c:set var="message" value="Bonjour JSTL" />
    <p>Variable : ${message}</p>
</body>
</html>
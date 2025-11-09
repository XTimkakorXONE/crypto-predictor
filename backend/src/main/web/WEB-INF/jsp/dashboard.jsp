<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>



<!doctype html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Crypto List</title>
</head>
<body style="background: aquamarine">
<h2>Список криптовалют</h2>
<div>
    <c:forEach var="crypto" items="${list}">
        <div>
            <strong>${crypto.name}</strong> (${crypto.symbol})
        </div>
    </c:forEach>
</div>
</body>
</html>


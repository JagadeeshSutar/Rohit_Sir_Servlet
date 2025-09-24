<%@ page import="java.util.Date" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="directive_include.jsp" %>
<%@ include file="scripting.jsp" %>

<html>
    <body>
        <!-- Expression from scripting tags -->
        <h1>Current date : <%= new Date() %></h1>
        
        <!-- JSTL usage -->
        <c:set var="name" value="Rohit"/>
        <h1>Hello, <c:out value="${name}"/></h1>
    </body>
</html>

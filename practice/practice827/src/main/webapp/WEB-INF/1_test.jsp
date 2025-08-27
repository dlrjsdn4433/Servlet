<%--
  Created by IntelliJ IDEA.
  User: i7E-63
  Date: 2025-08-27
  Time: 오후 5:48
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h1>짜잔</h1>
<%
    String a =(String) request.getAttribute("a");
    String b =(String) request.getAttribute("b");
%>
<h1>a = <%=a%></h1>
<h1>b = <%=b%></h1>
</body>
</html>

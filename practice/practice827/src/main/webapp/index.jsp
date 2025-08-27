<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
</head>
<body>
<h1><a href="jsp/1_test.jsp">테스트입니다.</a></h1>
<form action="1_test" method="post">
    <table>
        <td>
            <tr>1</tr>
            <tr><input type="text" name="1"></tr>
        </td>
        <td>
            <tr>2</tr>
            <tr><input type="text" name="2"></tr>
        </td>
        <td colspan="2">
            <button type="submit">버튼</button>
        </td>
    </table>
</form>
</body>
</html>
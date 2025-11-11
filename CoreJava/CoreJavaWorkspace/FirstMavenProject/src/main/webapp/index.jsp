<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
     <%@ page import="java.util.List" %>
    <%@ page import="java.util.ArrayList" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>Index page</h1>
<h1>Hello Index page</h1>
<h1>Declaration tag:</h1>
<%!
int id=10;
String name="Amit";

%>
<%
List<Integer> list = new ArrayList();
list.add(10);
list.add(20);
list.add(30);
list.add(40);
%>
<h1>Expression Tag</h1>
<h3>The id is :<%=id %></h3>
<h3>The name is : <%=name %></h3>

<h1>Print theList value</h1>
<%for(Integer x :list){ %>
<%=x %>
<%} %>
</body>
</html>
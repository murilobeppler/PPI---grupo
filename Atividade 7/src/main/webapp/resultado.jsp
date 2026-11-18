<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    boolean sucesso = Boolean.TRUE.equals(request.getAttribute("sucesso"));
    String paginaSucesso = (String) request.getAttribute("paginaSucesso");
    if (paginaSucesso==null) {
        paginaSucesso = "sucesso.jsp";
    }
%>
<% if(sucesso){ %>
    <jsp:forward page="<%= paginaSucesso %>" />
<% } else{ %>
    <jsp:forward page="erro.jsp" />
<% } %>
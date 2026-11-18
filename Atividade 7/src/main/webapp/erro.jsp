<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String mensagem = (String)request.getAttribute("mensagem");
    String voltar = (String)request.getAttribute("voltar");
    if (mensagem==null) {
        mensagem = "Ocorreu um erro ao processar a solicitação.";
    }
    if (voltar==null) {
        voltar = "pagina_inicial.jsp";
    }
%>
<!doctype html>
<html lang="pt-br">

<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Erro</title>
</head>

<body style="
      background-color: pink;
      border: 2px solid black;
      border-radius: 10px;
      padding: 3px;
    ">
  <jsp:include page="header.jsp" />

  <section>
    <h2>Ocorreu um erro ao processar a solicitação.</h2>
    <p><%= mensagem %></p>
    <a href="<%= voltar %>">Voltar</a>
  </section>

  <jsp:include page="footer.jsp" />
</body>

</html>
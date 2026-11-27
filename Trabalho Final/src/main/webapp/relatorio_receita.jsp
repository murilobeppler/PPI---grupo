<%-- PAGINA DE SUCESSO DO CADASTRO DE RECEITA (relatório do cadastro)
Recebe o atributo "receita" (Receita, já com o código gerado) do CadastrarReceitaServlet, via resultado.jsp. --%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.Locale, model.Receita" %>
<%
    Receita r = (Receita) request.getAttribute("receita");

    // Se abriram o .jsp direto (sem cadastrar nada), volta para o formulário
    if (r == null) {
        response.sendRedirect("formulario_receita.jsp");
        return;
    }

    // Ícone conforme o tipo de artesanato
    String icone = "other.png";
    if ("Costura".equals(r.getTipo())) icone = "tailoring.png";
    else if ("Crochê".equals(r.getTipo())) icone = "crochet.png";
    else if ("Tricô".equals(r.getTipo())) icone = "knitting.png";
    else if ("Cerâmica".equals(r.getTipo())) icone = "ceramics.png";
    else if ("Desenho".equals(r.getTipo())) icone = "painting.png";
%>
<%!
    // Evita que textos digitados pelo usuário quebrem o HTML; vazio vira "(não informado)"
    private String mostrar(String texto) {
        if (texto == null || texto.trim().isEmpty()) return "(não informado)";
        return texto.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                    .replace("\"", "&quot;").replace("'", "&#39;");
    }
%>
<!doctype html>
<html lang="pt-br">

<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Receita cadastrada</title>
</head>

<body style="
      background-color: pink;
      border: 2px solid black;
      border-radius: 10px;
      padding: 3px;
    ">
    <jsp:include page="header.jsp" />

    <section>
        <h2>Receita cadastrada com sucesso!</h2>
        <p>Código gerado: <b><%= mostrar(r.getCodigo()) %></b></p>

        <h3>
            Relatório do Cadastro
            <img src="assets/img/craftwork_images/<%= icone %>" alt="Ícone do artesanato"
                style="height: 30px; vertical-align: middle; margin-left: 10px;" />
        </h3>

        <p><strong>Nome:</strong> <%= mostrar(r.getNome()) %></p>
        <p><strong>Tipo de artesanato:</strong> <%= mostrar(r.getTipo()) %></p>
        <p><strong>Criador (ID do Usuário):</strong> <%= r.getUsuarioId() %></p>
        <p><strong>Preço:</strong> R$ <%= String.format(new Locale("pt", "BR"), "%,.2f", r.getPreco()) %></p>
        <p><strong>Descrição:</strong> <%= mostrar(r.getDescricao()) %></p>
        <p><strong>Resumo:</strong> <%= mostrar(r.getResumo()) %></p>
        <p><strong>Lista de materiais:</strong> <%= mostrar(r.getMateriais()) %></p>
        <p><strong>Link do vídeo:</strong> <%= mostrar(r.getUrlVideo()) %></p>
        <p><strong>PDF da receita:</strong>
            <% if (r.getUrlPdf() != null) { %>
                <a href="<%= r.getUrlPdf() %>" target="_blank">Abrir PDF</a>
            <% } else { %>
                (não enviado)
            <% } %>
        </p>

        <a href="formulario_receita.jsp">Voltar</a>
    </section>

    <jsp:include page="footer.jsp" />
</body>

</html>

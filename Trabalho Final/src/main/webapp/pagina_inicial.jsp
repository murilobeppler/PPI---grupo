<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, java.util.Map, java.util.Locale, java.text.SimpleDateFormat" %>
<%@ page import="model.Receita, model.Loja, model.Galeria" %>
<%-- Os dados vem do PaginaInicialServlet (/inicio). --%>
<%
    List<Receita> receitas = (List<Receita>) request.getAttribute("receitas");
    String erroBanco = (String) request.getAttribute("erroBanco");

    // Se abriram o .jsp direto (sem passar pelo servlet), manda para /inicio
    if (receitas == null && erroBanco == null) {
        response.sendRedirect("inicio");
        return;
    }

    List<Receita> projetos = (List<Receita>) request.getAttribute("projetos");
    Map<Integer, List<Galeria>> imagens = (Map<Integer, List<Galeria>>) request.getAttribute("imagens");
    List<Loja> lojasDestaque = (List<Loja>) request.getAttribute("lojasDestaque");
    String tipoSelecionado = (String) request.getAttribute("tipoSelecionado");
    if (tipoSelecionado == null) tipoSelecionado = "";
    String[] tipos = {"Costura", "Crochê", "Tricô", "Bordado", "Cerâmica", "Escultura", "Desenho", "Outros"};

    Locale ptBR = new Locale("pt", "BR");
    SimpleDateFormat formatoData = new SimpleDateFormat("d 'de' MMMM 'de' yyyy", ptBR);
%>
<%!
    // Evita que textos digitados pelos usuarios quebrem o HTML
    private String esc(String texto) {
        if (texto == null) return "";
        return texto.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                    .replace("\"", "&quot;").replace("'", "&#39;");
    }

    // Converte links do YouTube (watch?v= / youtu.be) para o formato de incorporacao (embed)
    private String linkEmbed(String url) {
        if (url == null) return null;
        String id = null;
        if (url.contains("/embed/")) return url;
        if (url.contains("watch?v=")) id = url.substring(url.indexOf("watch?v=") + 8);
        else if (url.contains("youtu.be/")) id = url.substring(url.indexOf("youtu.be/") + 9);
        else if (url.contains("/shorts/")) id = url.substring(url.indexOf("/shorts/") + 8);
        if (id == null) return null;
        int fim = id.indexOf('&');
        if (fim < 0) fim = id.indexOf('?');
        if (fim >= 0) id = id.substring(0, fim);
        return "https://www.youtube.com/embed/" + id;
    }
%>
<!doctype html>
<html lang="pt-br">
  <head>
    <meta charset="UTF-8" />
    <title>CriArte - Comunidade e Marketplace de Artesanato</title>
  </head>

  <body
    style="
      background-color: pink;
      border: 2px solid black;
      border-radius: 10px;
      padding: 3px;
    "
  >
    <jsp:include page="header.jsp" />

    <section>
      <p>
        O CriArte é um site de marketplace e comunidade digital focado no nicho
        de artesanato, como crochê, bordado, tricô, macramê, escultura,
        bijuteria e costura. Nosso foco é unir artesãos, permitindo a venda de
        receitas e tutoriais, criação de um portifólio e interação com os
        projetos de outros usuários, permitindo compartilhar técnicas novas,
        dicas e inspirações.
      </p>
    </section>

    <hr />

    <% if (erroBanco != null) { %>
      <p style="color: red; font-weight: bold">
        Não foi possível carregar os dados do banco: <%= esc(erroBanco) %>
      </p>
    <% } else { %>

    <section>
      <h2>Projetos da Comunidade</h2>
      <div style="display: flex; gap: 20px">
        <div style="width: 71%">
          <% if (projetos.isEmpty()) { %>
            <p>Nenhum projeto com imagem ou vídeo ainda.</p>
          <% } %>
          <% for (Receita p : projetos) {
               List<Galeria> fotos = imagens.get(p.getId());
               String video = linkEmbed(p.getUrlVideo()); %>
            <article style="border: 1px solid black; margin-bottom: 20px; padding: 5px">
              <h3><%= esc(p.getNome()) %></h3>
              <p>
                Postado por <b><%= esc(p.getCriador()) %></b>
                <% if (p.getCriadoEm() != null) { %>
                  em <%= formatoData.format(p.getCriadoEm()) %>
                <% } %>
              </p>
              <p><%= esc(p.getResumo() != null && !p.getResumo().isEmpty() ? p.getResumo() : p.getDescricao()) %></p>

              <% if (fotos != null && !fotos.isEmpty()) { %>
                <figure>
                  <% for (int i = 0; i < fotos.size() && i < 3; i++) { %>
                    <img
                      src="<%= esc(fotos.get(i).getUrlImagem()) %>"
                      title="<%= esc(p.getNome()) %>"
                      alt="Imagem de <%= esc(p.getNome()) %>"
                      width="300"
                      height="300"
                    />
                  <% } %>
                </figure>
              <% } %>

              <% if (video != null) { %>
                <iframe width="640" height="480" src="<%= esc(video) %>">O vídeo não pode ser tocado.</iframe>
              <% } else if (p.getUrlVideo() != null && !p.getUrlVideo().isEmpty()) { %>
                <p><a href="<%= esc(p.getUrlVideo()) %>" target="_blank">Ver vídeo</a></p>
              <% } %>
            </article>
          <% } %>
        </div>

        <aside style="border: 1px solid black; width: 29%; align-self: flex-start">
          <h3 align="center">Lojas em destaque</h3>
          <% if (lojasDestaque.isEmpty()) { %>
            <p align="center">Nenhuma loja ativa.</p>
          <% } else { %>
            <ol>
              <% for (Loja l : lojasDestaque) { %>
                <li><%= esc(l.getNome()) %> (<%= l.getQtdReceitas() %> receita<%= l.getQtdReceitas() == 1 ? "" : "s" %>)</li>
              <% } %>
            </ol>
          <% } %>
        </aside>
      </div>
    </section>
    <hr />

    <section>
      <h2 id="receitas">Receitas</h2>

      <form action="inicio#receitas" method="get">
        <label for="tipo">Tipo de artesanato:</label>
        <select id="tipo" name="tipo" onchange="this.form.submit()">
          <option value="">Todos</option>
          <% for (String t : tipos) { %>
            <option value="<%= t %>" <%= t.equals(tipoSelecionado) ? "selected" : "" %>><%= t %></option>
          <% } %>
        </select>
        <noscript><button type="submit">Filtrar</button></noscript>
      </form>
      <br />

      <% if (receitas.isEmpty()) { %>
        <p>Nenhuma receita encontrada<%= tipoSelecionado.isEmpty() ? "" : " do tipo " + esc(tipoSelecionado) %>.</p>
      <% } else { %>
        <table border="2" width="80%">
          <tr>
            <th>Código</th>
            <th>Nome da Receita</th>
            <th>Criador</th>
            <th>Valor</th>
            <th>Tipo de artesanato</th>
          </tr>
          <% for (Receita r : receitas) { %>
            <tr>
              <td><%= esc(r.getCodigo()) %></td>
              <td><%= esc(r.getNome()) %></td>
              <td><%= esc(r.getCriador()) %></td>
              <td>R$ <%= String.format(ptBR, "%,.2f", r.getPreco()) %></td>
              <td><%= esc(r.getTipo()) %></td>
            </tr>
          <% } %>
        </table>
        <p>Total: <%= receitas.size() %> receita(s).</p>
      <% } %>
    </section>
    <hr />

    <% } %>

    <jsp:include page="footer.jsp" />
  </body>
</html>

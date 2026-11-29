<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<header class="criarte-header">

    <a class="criarte-marca"
       href="${pageContext.request.contextPath}/inicio">

        <img src="${pageContext.request.contextPath}/assets/img/CA.png"
             alt="Logo CriArte">

        <span>CriArte</span>

    </a>

    <nav class="criarte-nav">

        <a href="${pageContext.request.contextPath}/inicio">
            Início
        </a>

        <a href="${pageContext.request.contextPath}/perfil">
            Meu perfil
        </a>

        <% if ("ADMIN".equals(session.getAttribute("usuarioTipo"))) { %>

            <a href="${pageContext.request.contextPath}/admin.jsp">
                Administração
            </a>

        <% } %>

        <a href="${pageContext.request.contextPath}/contato.jsp">
            Contato
        </a>

    </nav>

    <div class="criarte-conta">

        <% if (session.getAttribute("usuarioId") != null) { %>

            <form action="${pageContext.request.contextPath}/logout"
                  method="post">

                <button type="submit" class="criarte-logout">
                    Sair
                </button>

            </form>

        <% } %>

    </div>

</header>
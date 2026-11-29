<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login | CriArte</title>
    <jsp:include page="head.jsp" />
</head>

<body class="pagina-login">

    <main class="login-container">

        <img class="login-logo"
             src="${pageContext.request.contextPath}/assets/img/CA.png"
             alt="Logo CriArte">

        <h1>CriArte</h1>
        <p class="login-subtitulo">Onde a criatividade ganha vida.</p>

        <h2>Bem-vindo!</h2>
        <p>Entre na sua conta para continuar.</p>
<% if ("sucesso".equals(request.getParameter("cadastro"))) { %>
    <p class="login-sucesso">
        Conta criada com sucesso! Faça seu login.
    </p>
<% } %>

        <form action="${pageContext.request.contextPath}/login" method="post">

            <label for="email">E-mail</label>
            <input type="email" id="email" name="email"
                   placeholder="Digite seu e-mail"
                   autocomplete="username" required>

            <label for="senha">Senha</label>
            <input type="password" id="senha" name="senha"
                   placeholder="Digite sua senha"
                   autocomplete="current-password" required>

            <% if (request.getAttribute("erro") != null) { %>
                <p class="login-erro">
                    E-mail ou senha inválidos.
                </p>
            <% } %>

            <button type="submit" class="login-botao">
                Entrar
            </button>

        </form>

        <p class="login-cadastro">
            Ainda não tem uma conta?
            <a href="${pageContext.request.contextPath}/cadastro.jsp">
                Cadastre-se
            </a>
        </p>

    </main>

</body>
</html>
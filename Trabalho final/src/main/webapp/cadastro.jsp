<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="pt-BR">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Cadastro | CriArte</title>
    <jsp:include page="head.jsp" />
</head>

<body class="pagina-login">

    <main class="login-container cadastro-container">

        <img class="login-logo"
             src="${pageContext.request.contextPath}/assets/img/CA.png"
             alt="Logo CriArte">

        <h1>CriArte</h1>
        <p class="login-subtitulo">Onde a criatividade ganha vida.</p>

        <h2>Crie sua conta</h2>
        <p>Faça parte da nossa comunidade de artesanato.</p>

        <form action="${pageContext.request.contextPath}/cadastro"
              method="post" enctype="multipart/form-data">

            <label for="nome">Nome completo</label>
            <input type="text" name="nome" id="nome"
                   placeholder="Digite seu nome"
                   maxlength="100" required>

            <label for="username">Nome de usuário</label>
            <input type="text" name="username" id="username"
                   placeholder="Escolha seu nome de usuário"
                   maxlength="50" required>

            <label for="email">E-mail</label>
            <input type="email" name="email" id="email"
                   placeholder="Digite seu e-mail"
                   maxlength="100" required>

            <label for="senha">Senha</label>
            <input type="password" name="senha" id="senha"
                   placeholder="Crie uma senha"
                   autocomplete="new-password"
                   minlength="8" maxlength="72" required>

            <label for="confirmar_senha">Confirme sua senha</label>
            <input type="password" name="confirmar_senha"
                   id="confirmar_senha"
                   placeholder="Digite sua senha novamente"
                   autocomplete="new-password" required>

            <label for="sexo">Gênero</label>
            <select name="sexo" id="sexo" required>
                <option value="" disabled selected>Selecione uma opção</option>
                <option value="Masculino">Masculino</option>
                <option value="Feminino">Feminino</option>
                <option value="Outro">Outro</option>
                <option value="Prefiro não informar">Prefiro não informar</option>
            </select>

            <label for="contato">Contato (opcional)</label>
            <input type="tel" name="contato" id="contato"
                   placeholder="Digite seu telefone"
                   maxlength="50">

            <label for="foto_perfil">Foto de perfil (opcional)</label>
            <input type="file" name="foto_perfil" id="foto_perfil"
                   accept="image/png, image/jpeg">

            <div class="cadastro-termos">
                <input type="checkbox" name="aceita_termos"
                       id="aceita_termos" checked required>
                <label for="aceita_termos">
                    Aceito os termos de uso do CriArte.
                </label>
            </div>

            <% if (request.getAttribute("erroCadastro") != null) { %>
                <p class="login-erro">
                    <%= request.getAttribute("erroCadastro") %>
                </p>
            <% } %>

            <button type="submit" class="login-botao">
                Criar conta
            </button>

        </form>

        <p class="login-cadastro">
            Já possui uma conta?
            <a href="${pageContext.request.contextPath}/login.jsp">
                Faça login
            </a>
        </p>

    </main>

</body>
</html>
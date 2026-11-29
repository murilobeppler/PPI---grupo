<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!doctype html>
<html lang="pt-br">

<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Cadastro: Usuário</title>
 <jsp:include page="head.jsp" />
  </head>

  <body>
    <jsp:include page="header.jsp" />

      <div class="perfil-container">
        <% if ("true".equals(request.getParameter("alterada"))) { %>
          <p class="perfil-sucesso">Usuário alterado com sucesso!</p>
        <% } %>
        <% if ("true".equals(request.getParameter("removida"))) { %>
          <p class="perfil-sucesso">Usuário removido com sucesso!</p>
        <% } %>
        <% if ("naoencontrado".equals(request.getParameter("erro"))) { %>
          <p class="login-erro">Nenhum usuário encontrado com esse ID.</p>
        <% } else if ("senha".equals(request.getParameter("erro"))) { %>
          <p class="login-erro">A nova senha deve ter pelo menos 8 caracteres.</p>
        <% } else if (request.getParameter("erro") != null) { %>
          <p class="login-erro">Não foi possível realizar a operação.</p>
        <% } %>
      </div>

  <form action="CadastrarUsuario" method="post" enctype="multipart/form-data">
    <fieldset>
      <legend>Cadastro de Usuário</legend>
      <label for="user">Nome: </label>
      <br />
      <input type="text" name="nome" placeholder="Inserir nome identificador" id="nome" required />
      <br />
      <label for="usuario">Usuário </label>
      <br />
      <input type="text" name="username" placeholder="Inserir usuário" id="username" required />
      <br />
      <p>Gênero:</p>
      <input type="radio" name="sexo" id="masculino" value="Masculino" required />
      <label for="masculino">Masculino</label>
      <input type="radio" name="sexo" id="feminino" value="Feminino" required />
      <label for="feminino">Feminino</label>
      <input type="radio" name="sexo" id="outro" value="Outro" required />
      <label for="outro">Outro</label>
      <input type="radio" name="sexo" id="prefiroNaoInformar" value="Prefiro não informar" required />
      <label for="prefiroNaoInformar">Prefiro não informar</label>
      <br />
      <label for="email">Email: </label>
      <br />
      <input type="email" name="email" placeholder="exemplo@exemplo.com" id="email" required />
      <br />
      <label for="senha">Senha: </label>
      <br />
      <input type="password" name="senha" placeholder="Inserir senha" id="senha" required />
      <br />
      <label for="telefone">Contato: </label>
      <br />
      <input type="tel" name="contato" placeholder="Inserir número de telefone" id="contato" maxlength="50" />
      <br />
      <label for="perfil">Imagem de Perfil</label>
      <br />
      <input type="file" name="foto_perfil" id="foto_perfil" accept="image/png, image/jpeg" />
      <br />
      <label for="termos">Aceito os termos de uso da Empresa</label>
      <input type="checkbox" name="aceita_termos" id="aceita_termos" checked required />
      <br />
      <button type="submit">Enviar</button>
      <br />
      <button type="reset">Resetar</button>
    </fieldset>
  </form>

  <form action="ConsultarUsuario" method="get" id="formUsuarioConsulta">
    <fieldset>
      <legend>Consulta de Usuário</legend>

      <label for="usuario_id_consulta">ID do Usuário:</label>
      <br />
      <input type="number" id="usuario_id_consulta" name="usuario_id" placeholder="Digite o ID para consultar"
        required />
      <br /><br />
      <button type="submit">Consultar</button>
    </fieldset>
  </form>

  <form action="AlterarUsuario" method="post" id="formUsuarioAlteracao" enctype="multipart/form-data">
    <fieldset>
      <legend>Alteração de Usuário</legend>

      <label for="usuario_id_alteracao">ID do Usuário:</label>
      <br />
      <input type="number" id="usuario_id_alteracao" name="usuario_id" placeholder="Digite o ID a ser alterado"
        required />
      <br /><br />

      <label for="nome_alteracao">Nome: </label>
      <br />
      <input type="text" name="nome" placeholder="Inserir novo nome" id="nome_alteracao" />
      <br />

      <label for="username_alteracao">Usuário: </label>
      <br />
      <input type="text" name="username" placeholder="Inserir novo usuário" id="username_alteracao" />
      <br />

      <p>Gênero:</p>
      <input type="radio" name="sexo" id="masculino_alteracao" value="Masculino" />
      <label for="masculino_alteracao">Masculino</label>
      <input type="radio" name="sexo" id="feminino_alteracao" value="Feminino" />
      <label for="feminino_alteracao">Feminino</label>
      <input type="radio" name="sexo" id="outro_alteracao" value="Outro" />
      <label for="outro_alteracao">Outro</label>
      <input type="radio" name="sexo" id="prefiroNaoInformar_alteracao" value="Prefiro não informar" />
      <label for="prefiroNaoInformar_alteracao">Prefiro não informar</label>
      <br />

      <label for="senha_alteracao">Senha: </label>
      <br />
      <input type="password" name="senha" placeholder="Inserir nova senha" id="senha_alteracao" />
      <br />

      <label for="contato_alteracao">Contato: </label>
      <br />
      <input type="tel" name="contato" placeholder="Inserir novo número de telefone" id="contato_alteracao"
        maxlength="50" />
      <br />

      <label for="foto_perfil_alteracao">Nova Imagem de Perfil</label>
      <br />
      <input type="file" name="foto_perfil" id="foto_perfil_alteracao" accept="image/png, image/jpeg" />
      <br />

      <br />

      <button type="submit">Alterar</button>
    </fieldset>
  </form>

  <form action="RemoverUsuario" method="post" id="formUsuarioRemocao">
    <fieldset>
      <legend>Remoção de Usuário</legend>

      <label for="usuario_id_remocao">ID do Usuário:</label>
      <br />
      <input type="number" id="usuario_id_remocao" name="usuario_id" placeholder="Digite o ID para remover" required />
      <br /><br />
      <button type="submit">Remover</button>
    </fieldset>
  </form>

 <jsp:include page="footer.jsp" />
</body>

</html>
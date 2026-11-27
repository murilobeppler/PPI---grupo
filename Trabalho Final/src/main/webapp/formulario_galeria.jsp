<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!doctype html>
<html lang="pt-br">

<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Cadastro: Galeria</title>
</head>

<body style="
      background-color: pink;
      border: 2px solid black;
      border-radius: 10px;
      padding: 3px;
    ">
     <jsp:include page="header.jsp" />
    <hr>
    <section>
        <form action="CadastrarGaleria" method="post" id="formGaleria" enctype="multipart/form-data">

            <h4>Cadastro de Galeria</h4>

            <label for="receita_id">ID da receita:</label>
            <br />
            <input type="number" id="receita_id" name="receita_id" placeholder="Digite o ID da receita" required />
            <br />

            <label for="url_imagem">Imagens da galeria:</label>
            <br />
            <input type="file" id="url_imagem" name="url_imagem" accept="image/*" multiple required />
            <br />
            <br />

            <button type="submit">Enviar</button>

            <button type="reset">Resetar</button>

        </form>

        <hr>

        <form action="ConsultarGaleria" method="get" id="formGaleriaConsulta">
            <h4>Consulta de Galeria</h4>

            <label for="receita_id_consulta">ID da receita:</label>
            <br />
            <input type="number" id="receita_id_consulta" name="receita_id" placeholder="Digite o ID para consultar" />
            <br />
            <br />
            <button type="submit">Consultar</button>
        </form>

        <hr>

        <form action="AlterarGaleria" method="post" id="formGaleriaAlteracao" enctype="multipart/form-data">
            <h4>Alteração de Galeria</h4>

            <label for="imagem_id_alteracao">ID da imagem:</label>
            <br />
            <input type="number" id="imagem_id_alteracao" name="imagem_id" placeholder="Digite o ID da imagem" required />
            <br />

            <label for="url_imagem_alteracao">Nova imagem:</label>
            <br />
            <input type="file" id="url_imagem_alteracao" name="url_imagem" accept="image/*" required />
            <br />
            <br />
            <button type="submit">Alterar</button>
        </form>

        <hr>

        <form action="RemoverGaleria" method="post" id="formGaleriaRemocao">
            <h4>Remoção de Galeria</h4>

            <label for="imagem_id_remocao">ID da imagem (veja na consulta):</label>
            <br />
            <input type="number" id="imagem_id_remocao" name="imagem_id" placeholder="Digite o ID da imagem" required />
            <br />
            <br />
            <button type="submit">Remover</button>
        </form>
    </section>
 <jsp:include page="footer.jsp" />
</body>

</html>
package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.UsuarioDAO;
import model.Usuario;
import util.SenhaUtil;

@MultipartConfig(maxFileSize = 4194304, maxRequestSize = 5242880)
@WebServlet("/cadastro")
public class CadastroServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {
            String nome = request.getParameter("nome");
            String username = request.getParameter("username");
            String email = request.getParameter("email");
            String senha = request.getParameter("senha");
            String confirmarSenha = request.getParameter("confirmar_senha");
            String sexo = request.getParameter("sexo");
            String contato = request.getParameter("contato");

            boolean termos = request.getParameter("aceita_termos") != null;

            if (nome == null || nome.trim().isEmpty()
                    || username == null || username.trim().isEmpty()
                    || email == null || email.trim().isEmpty()
                    || senha == null || senha.length() < 8
                    || senha.getBytes(java.nio.charset.StandardCharsets.UTF_8).length > 72
                    || sexo == null) {

                request.setAttribute("erroCadastro",
                        "Preencha corretamente os campos obrigatórios.");

                request.getRequestDispatcher("/cadastro.jsp")
                       .forward(request, response);
                return;
            }

            if (!senha.equals(confirmarSenha)) {

                request.setAttribute("erroCadastro",
                        "As senhas não coincidem.");

                request.getRequestDispatcher("/cadastro.jsp")
                       .forward(request, response);
                return;
            }

            if (!termos) {

                request.setAttribute("erroCadastro",
                        "Você precisa aceitar os termos de uso.");

                request.getRequestDispatcher("/cadastro.jsp")
                       .forward(request, response);
                return;
            }

            javaBeans.UploadBeanSeguro upl =
                    new javaBeans.UploadBeanSeguro();

            upl.setDiretorio("uploads");
            upl.setSize(4);
            upl.setExtensoesPermitidas("jpg, jpeg, png");

            String urlFotoUsuario = null;

            if (request.getPart("foto_perfil") != null
                    && request.getPart("foto_perfil").getSize() > 0) {

                urlFotoUsuario = upl.processarArquivo(
                        request, getServletContext(), "foto_perfil");
            }

            Usuario novoUsuario = new Usuario();

            novoUsuario.setNome(nome.trim());
            novoUsuario.setUsername(username.trim());
            novoUsuario.setEmail(email.trim());
            novoUsuario.setSenha(SenhaUtil.gerarHash(senha));
            novoUsuario.setSexo(sexo);
            novoUsuario.setContato(contato);
            novoUsuario.setAceitaTermos(termos);
            novoUsuario.setFotoPerfil(urlFotoUsuario);
            novoUsuario.setTipo("USUARIO");

            UsuarioDAO usuarioDAO = new UsuarioDAO();
            usuarioDAO.adiciona(novoUsuario);

        } catch (Exception e) {

            log("Erro no cadastro de usuário", e);

            request.setAttribute("erroCadastro",
                    "Não foi possível criar a conta. "
                    + "Verifique os dados, o e-mail e o nome de usuário.");

            request.getRequestDispatcher("/cadastro.jsp")
                   .forward(request, response);
            return;
        }

        response.sendRedirect(request.getContextPath()
                + "/login.jsp?cadastro=sucesso");
    }
}
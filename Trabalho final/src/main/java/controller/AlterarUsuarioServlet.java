package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.UsuarioDAO;
import model.Usuario;
import util.SenhaUtil;

@MultipartConfig(maxFileSize = 4194304, maxRequestSize = 5242880)
@WebServlet("/AlterarUsuario")
public class AlterarUsuarioServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession sessao = request.getSession(false);

        if (sessao == null || sessao.getAttribute("usuarioId") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        int usuarioLogado = (Integer) sessao.getAttribute("usuarioId");

        boolean admin = "ADMIN".equals(
                sessao.getAttribute("usuarioTipo"));

        boolean proprioPerfil = "perfil".equals(
                request.getParameter("origem"));

        String destino = admin && !proprioPerfil
                ? "/formulario_usuario.jsp"
                : "/perfil";

        try {

            int id;

            if (admin && !proprioPerfil) {
                id = Integer.parseInt(request.getParameter("usuario_id"));
            } else {
                id = usuarioLogado;
            }

            UsuarioDAO usuarioDAO = new UsuarioDAO();
            Usuario usuario = usuarioDAO.buscarPorId(id);

            if (usuario == null) {
                response.sendRedirect(request.getContextPath()
                        + destino + "?erro=naoencontrado");
                return;
            }

            if (request.getParameter("nome") != null
                    && !request.getParameter("nome").trim().isEmpty())
                usuario.setNome(request.getParameter("nome").trim());

            if (request.getParameter("username") != null
                    && !request.getParameter("username").trim().isEmpty())
                usuario.setUsername(request.getParameter("username").trim());

            if (request.getParameter("sexo") != null
                    && !request.getParameter("sexo").isEmpty())
                usuario.setSexo(request.getParameter("sexo"));

            if (request.getParameter("senha") != null
                    && !request.getParameter("senha").isEmpty()) {

                String senha = request.getParameter("senha");

                if (senha.length() < 8) {
                    response.sendRedirect(request.getContextPath()
                            + destino + "?erro=senha");
                    return;
                }

                usuario.setSenha(SenhaUtil.gerarHash(senha));
            }

            if (request.getParameter("contato") != null
                 && !request.getParameter("contato").isEmpty())
                usuario.setContato(request.getParameter("contato"));

            javaBeans.UploadBeanSeguro upl =
                    new javaBeans.UploadBeanSeguro();

            upl.setDiretorio("uploads");
            upl.setSize(4);
            upl.setExtensoesPermitidas("jpg, jpeg, png, gif");

            if (request.getPart("foto_perfil") != null
                    && request.getPart("foto_perfil").getSize() > 0) {

                String novaFoto = upl.processarArquivo(
                        request, getServletContext(), "foto_perfil");

                if (novaFoto != null) {
                    usuario.setFotoPerfil(novaFoto);
                }
            }

            usuarioDAO.altera(usuario);

            if (id == usuarioLogado) {
                sessao.setAttribute("usuarioNome", usuario.getNome());
            }

            response.sendRedirect(request.getContextPath()
                    + destino + "?alterada=true");

        } catch (Exception e) {

            log("Erro ao alterar usuário", e);

            response.sendRedirect(request.getContextPath()
                    + destino + "?erro=alteracao");
        }
    }
}
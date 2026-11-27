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
import util.ConnectionFactory;

@MultipartConfig
@WebServlet("/AlterarUsuario")
public class AlterarUsuarioServlet extends HttpServlet {

    private UsuarioDAO usuarioDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        usuarioDAO = new UsuarioDAO();
    }

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {
            int id = Integer.parseInt(request.getParameter("usuario_id"));

            // Parte dos dados atuais e troca so o que foi preenchido no formulario
            Usuario usuario = usuarioDAO.buscarPorId(id);
            if (usuario == null) {
                response.sendRedirect("formulario_usuario.jsp?erro=naoencontrado");
                return;
            }

            if (request.getParameter("nome") != null && !request.getParameter("nome").isEmpty())
                usuario.setNome(request.getParameter("nome"));
            if (request.getParameter("username") != null && !request.getParameter("username").isEmpty())
                usuario.setUsername(request.getParameter("username"));
            if (request.getParameter("sexo") != null && !request.getParameter("sexo").isEmpty())
                usuario.setSexo(request.getParameter("sexo"));
            if (request.getParameter("senha") != null && !request.getParameter("senha").isEmpty())
                usuario.setSenha(request.getParameter("senha"));
            if (request.getParameter("contato") != null && !request.getParameter("contato").isEmpty())
                usuario.setContato(request.getParameter("contato"));

            javaBeans.UploadBeanSeguro upl = new javaBeans.UploadBeanSeguro();
            upl.setDiretorio("uploads");
            upl.setSize(4); // 4 MB
            upl.setExtensoesPermitidas("jpg, jpeg, png, gif");
            String novaFoto = upl.processarArquivo(request, getServletContext(), "foto_perfil");
            if (novaFoto != null) {
                usuario.setFotoPerfil(novaFoto);
            }

            usuarioDAO.altera(usuario);

            response.sendRedirect("formulario_usuario.jsp?alterada=true");

        } catch (

        Exception e) {
            response.getWriter().println("Erro: " + e.getMessage());
        }
    }

    @Override
    public void destroy() {
        ConnectionFactory.fecharConexao();
        usuarioDAO = null;
        super.destroy();
    }
}

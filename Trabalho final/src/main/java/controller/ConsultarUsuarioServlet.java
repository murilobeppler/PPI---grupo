package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.UsuarioDAO;
import model.Usuario;
import util.ConnectionFactory;

@MultipartConfig
@WebServlet("/ConsultarUsuario")
public class ConsultarUsuarioServlet extends HttpServlet {

    private UsuarioDAO usuarioDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        usuarioDAO = new UsuarioDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String usuarioIdStr = request.getParameter("usuario_id");

        if (usuarioIdStr != null && !usuarioIdStr.isEmpty()) {
            int id = Integer.parseInt(usuarioIdStr);

            Usuario usuario = usuarioDAO.buscarPorId(id);

            if (usuario == null) {
                request.setAttribute("sucesso", false);
                request.setAttribute("mensagem", "Nenhum usuário encontrado com o ID " + id + ".");
            } else {
                request.setAttribute("sucesso", true);
                request.setAttribute("usuario", usuario);
                request.setAttribute("paginaSucesso", "consulta_usuario.jsp");
            }
            request.setAttribute("voltar", "formulario_usuario.jsp");
            request.getRequestDispatcher("resultado.jsp").forward(request, response);
        } else {
            response.sendRedirect("formulario_usuario.jsp");
        }
    }

    @Override
    public void destroy() {
        ConnectionFactory.fecharConexao();
        usuarioDAO = null;
        super.destroy();
    }
}

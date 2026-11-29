package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.UsuarioDAO;
import model.Usuario;

@WebServlet("/perfil")
public class PerfilServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sessao = request.getSession(false);

        if (sessao == null || sessao.getAttribute("usuarioId") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        int id = (Integer) sessao.getAttribute("usuarioId");

        UsuarioDAO usuarioDAO = new UsuarioDAO();
        Usuario usuario = usuarioDAO.buscarPorId(id);

        if (usuario == null || !usuario.isAtivo()) {
            sessao.invalidate();
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        usuario.setSenha(null);

        request.setAttribute("usuario", usuario);

        request.getRequestDispatcher("/perfil.jsp")
               .forward(request, response);
    }
}
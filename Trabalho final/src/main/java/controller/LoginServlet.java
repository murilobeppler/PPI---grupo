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
import util.SenhaUtil;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String senha = request.getParameter("senha");

        UsuarioDAO usuarioDAO = new UsuarioDAO();
        Usuario usuario = usuarioDAO.buscarPorEmail(email);

        if (usuario != null && SenhaUtil.verificarSenha(senha, usuario.getSenha())) {

            HttpSession sessaoAnterior = request.getSession(false);

            if (sessaoAnterior != null) {
                sessaoAnterior.invalidate();
            }

            HttpSession sessao = request.getSession();

            sessao.setAttribute("usuarioId", usuario.getId());
            sessao.setAttribute("usuarioNome", usuario.getNome());
            sessao.setAttribute("usuarioTipo", usuario.getTipo());

            sessao.setMaxInactiveInterval(30 * 60);

            if (usuario.isAdmin()) {
                response.sendRedirect(request.getContextPath() + "/admin.jsp");
            } else {
                response.sendRedirect(request.getContextPath() + "/inicio");
            }

        } else {
            request.setAttribute("erro", true);
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
}
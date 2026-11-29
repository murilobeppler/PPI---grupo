package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.Loja;
import dao.LojaDAO;
import util.ConnectionFactory;

@MultipartConfig
@WebServlet("/RemoverLoja")
public class RemoverLojaServlet extends HttpServlet {
    private LojaDAO lojaDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        lojaDAO = new LojaDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idStr = request.getParameter("loja_id");

        if (idStr != null && !idStr.isEmpty()) {
            int id = Integer.parseInt(idStr);
            HttpSession sessao = request.getSession(false);

int usuarioLogado = (Integer) sessao.getAttribute("usuarioId");

boolean admin = "ADMIN".equals(
        sessao.getAttribute("usuarioTipo"));

Loja loja = lojaDAO.buscarPorId(id);

if (loja == null) {
    response.sendRedirect("formulario_loja.jsp?erro=naoencontrada");
    return;
}

if (!admin && loja.getUsuarioId() != usuarioLogado) {
    response.sendError(HttpServletResponse.SC_FORBIDDEN);
    return;
}

lojaDAO.remove(id);

            response.sendRedirect("formulario_loja.jsp?removida=true");
        }
    }

    @Override
    public void destroy(){
        ConnectionFactory.fecharConexao();
        lojaDAO = null;
        super.destroy();
    }
}
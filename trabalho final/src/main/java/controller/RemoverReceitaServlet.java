package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Receita;
import dao.ReceitaDAO;
import util.ConnectionFactory;

@MultipartConfig
@WebServlet("/RemoverReceita")
public class RemoverReceitaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ReceitaDAO receitaDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        this.receitaDAO = new ReceitaDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String codigo = request.getParameter("codigo");

        if (codigo != null && !codigo.isEmpty()) {
            HttpSession sessao = request.getSession(false);

int usuarioLogado = (Integer) sessao.getAttribute("usuarioId");

boolean admin = "ADMIN".equals(
        sessao.getAttribute("usuarioTipo"));

Receita receita = receitaDAO.buscarPorCodigo(codigo);

if (receita == null) {
    response.sendRedirect("formulario_receita.jsp?erro=naoencontrada");
    return;
}

if (!admin && receita.getUsuarioId() != usuarioLogado) {
    response.sendError(HttpServletResponse.SC_FORBIDDEN);
    return;
}

receitaDAO.remove(codigo);
            response.sendRedirect("formulario_receita.jsp?removida=true");
        }
    }

    @Override
    public void destroy() {
        ConnectionFactory.fecharConexao();
        this.receitaDAO = null;
        super.destroy();
    }

}
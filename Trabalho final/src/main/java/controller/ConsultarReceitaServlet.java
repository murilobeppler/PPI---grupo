package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import dao.ReceitaDAO;
import model.Receita;
import util.ConnectionFactory;

@MultipartConfig
@WebServlet("/ConsultarReceita")
public class ConsultarReceitaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private ReceitaDAO receitaDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        receitaDAO = new ReceitaDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String codigo = request.getParameter("codigo");

        if (codigo != null && !codigo.isEmpty()) {
            Receita receita = receitaDAO.buscarPorCodigo(codigo);
            HttpSession sessao = request.getSession(false);

            int usuarioLogado = (Integer) sessao.getAttribute("usuarioId");

            boolean admin = "ADMIN".equals(
                    sessao.getAttribute("usuarioTipo"));

            if (receita != null && !admin
                    && receita.getUsuarioId() != usuarioLogado) {

                response.sendError(HttpServletResponse.SC_FORBIDDEN);
                return;
            }

            if (receita == null) {
                request.setAttribute("sucesso", false);
                request.setAttribute("mensagem", "Nenhuma receita encontrada com o código " + codigo + ".");
            } else {
                request.setAttribute("sucesso", true);
                request.setAttribute("receita", receita);
                request.setAttribute("paginaSucesso", "consulta_receita.jsp");
            }
            request.setAttribute("voltar", "formulario_receita.jsp");
            request.getRequestDispatcher("resultado.jsp").forward(request, response);
        }
    }

    @Override
    public void destroy() {
        ConnectionFactory.fecharConexao();
        receitaDAO = null;
        super.destroy();
    }
}
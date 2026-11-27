package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.ReceitaDAO;
import util.ConnectionFactory;

@WebServlet("/RemoverTodasReceitas")
public class RemoverTodasReceitasServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private ReceitaDAO receitaDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        receitaDAO = new ReceitaDAO();
    }

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        if (!"POST".equalsIgnoreCase(request.getMethod())) {
            response.sendRedirect("formulario_receita.jsp");
            return;
        }

        try {
            int removidas = receitaDAO.removerTodas();
            request.setAttribute("sucesso", true);
            request.setAttribute("mensagem", removidas + " receita(s) removida(s), junto com as imagens da galeria.");
        } catch (Exception e) {
            request.setAttribute("sucesso", false);
            request.setAttribute("mensagem", "Nao foi possivel remover as receitas: " + e.getMessage());
        }
        request.setAttribute("voltar", "formulario_receita.jsp");
        request.getRequestDispatcher("resultado.jsp").forward(request, response);
    }

    @Override
    public void destroy() {
        ConnectionFactory.fecharConexao();
        receitaDAO = null;
        super.destroy();
    }
}

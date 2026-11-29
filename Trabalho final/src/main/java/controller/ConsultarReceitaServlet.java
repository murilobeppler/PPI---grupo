package controller;

import java.io.IOException;
import java.io.PrintWriter;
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

            response.setContentType("text/html; charset=UTF-8");
            PrintWriter out = response.getWriter();

            if (receita != null) {
                out.println("<html><body><h2>Receita Encontrada:</h2>");
                out.println("<p>Nome: " + receita.getNome() + "</p>");
                out.println("<p>Tipo: " + receita.getTipo() + "</p>");
                out.println("<p>Resumo: " + receita.getResumo() + "</p>");
                if (receita.getUrlPdf() != null && !receita.getUrlPdf().isEmpty()) {
                    out.println("<p><strong>PDF da Receita:</strong> <a href='" + receita.getUrlPdf() + "' download>Baixar PDF da Receita</a></p>");
                }
                out.println("</body></html>");
            } else {
                out.println("<h2>Receita não encontrada com este código.</h2>");
            }
        }
    }

    @Override
    public void destroy() {
        ConnectionFactory.fecharConexao();
        receitaDAO = null;
        super.destroy();
    }
}
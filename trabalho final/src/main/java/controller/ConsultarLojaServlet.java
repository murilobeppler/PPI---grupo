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

import dao.LojaDAO;
import model.Loja;
import util.ConnectionFactory;

@MultipartConfig
@WebServlet("/ConsultarLoja")
public class ConsultarLojaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private LojaDAO lojaDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        lojaDAO = new LojaDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idStr = request.getParameter("loja_id");

        if (idStr != null && !idStr.isEmpty()) {
            int id = Integer.parseInt(idStr);
	    Loja loja = lojaDAO.buscarPorId(id);
            HttpSession sessao = request.getSession(false);

int usuarioLogado = (Integer) sessao.getAttribute("usuarioId");

boolean admin = "ADMIN".equals(
        sessao.getAttribute("usuarioTipo"));

if (loja != null && !admin
        && loja.getUsuarioId() != usuarioLogado) {

    response.sendError(HttpServletResponse.SC_FORBIDDEN);
    return;
}

            response.setContentType("text/html; charset=UTF-8");
            PrintWriter out = response.getWriter();

            if (loja != null) {
                out.println("<html><body><h2>Loja Encontrada:</h2>");
                out.println("<p>Nome: " + loja.getNome() + "</p>");
                out.println("<p>Descrição: " + loja.getDescricao() + "</p>");
                if (loja.getFotoPerfil() != null && !loja.getFotoPerfil().isEmpty()) {
                    out.println("<p><strong>Foto da Loja:</strong> <a href='" + loja.getFotoPerfil() + "' download>Baixar Foto da Loja</a></p>");
                }
                out.println("</body></html>");
            } else {
                out.println("<h2>Loja não encontrada.</h2>");
            }
        }
    }

    @Override
    public void destroy() {
        ConnectionFactory.fecharConexao();
        lojaDAO = null;
        super.destroy();
    }
}
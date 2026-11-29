package controller;

import java.io.IOException;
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

            if (loja == null) {
                request.setAttribute("sucesso", false);
                request.setAttribute("mensagem", "Nenhuma loja encontrada com o ID " + id + ".");
            } else {
                request.setAttribute("sucesso", true);
                request.setAttribute("loja", loja);
                request.setAttribute("paginaSucesso", "consulta_loja.jsp");
            }
            request.setAttribute("voltar", "formulario_loja.jsp");
            request.getRequestDispatcher("resultado.jsp").forward(request, response);
        }
    }

    @Override
    public void destroy() {
        ConnectionFactory.fecharConexao();
        lojaDAO = null;
        super.destroy();
    }
}
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.GaleriaDAO;
import model.Galeria;
import util.ConnectionFactory;

@MultipartConfig
@WebServlet("/ConsultarGaleria")
public class ConsultarGaleriaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private GaleriaDAO galeriaDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        galeriaDAO = new GaleriaDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String receitaIdStr = request.getParameter("receita_id");

        if (receitaIdStr != null && !receitaIdStr.isEmpty()) {
            int receitaId = Integer.parseInt(receitaIdStr);
HttpSession sessao = request.getSession(false);

int usuarioLogado = (Integer) sessao.getAttribute("usuarioId");

boolean admin = "ADMIN".equals(
        sessao.getAttribute("usuarioTipo"));

if (!admin && !galeriaDAO.receitaPertenceAoUsuario(
        receitaId, usuarioLogado)) {

    response.sendError(HttpServletResponse.SC_FORBIDDEN);
    return;
}
            List<Galeria> imagens = galeriaDAO.listarPorReceitaId(receitaId);

            response.setContentType("text/html; charset=UTF-8");
            PrintWriter out = response.getWriter();

            out.println("<html><body><h2>Galeria da Receita ID: " + receitaId + "</h2>");
            if (!imagens.isEmpty()) {
                out.println("<ul>");
                for (Galeria img : imagens) {
                    out.println("<li>ID da Imagem: " + img.getId() + " | <a href='" + img.getUrlImagem() + "' download>Baixar Imagem</a></li>");
                }
                out.println("</ul>");
            } else {
                out.println("<p>Nenhuma imagem encontrada para esta receita.</p>");
            }
            out.println("<a href='formulario_galeria.jsp'>Voltar</a>");
            out.println("</body></html>");
        }
    }

    @Override
    public void destroy() {
        ConnectionFactory.fecharConexao();
        galeriaDAO = null;
        super.destroy();
    }
}
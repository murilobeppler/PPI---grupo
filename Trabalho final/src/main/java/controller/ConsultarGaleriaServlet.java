package controller;

import java.io.IOException;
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

            if (imagens.isEmpty()) {
                request.setAttribute("sucesso", false);
                request.setAttribute("mensagem", "Nenhuma imagem encontrada para a receita de ID " + receitaId + ".");
            } else {
                request.setAttribute("sucesso", true);
                request.setAttribute("imagens", imagens);
                request.setAttribute("receitaId", receitaId);
                request.setAttribute("paginaSucesso", "consulta_galeria.jsp");
            }
            request.setAttribute("voltar", "formulario_galeria.jsp");
            request.getRequestDispatcher("resultado.jsp").forward(request, response);
        }
    }

    @Override
    public void destroy() {
        ConnectionFactory.fecharConexao();
        galeriaDAO = null;
        super.destroy();
    }
}
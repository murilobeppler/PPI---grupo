package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.GaleriaDAO;
import util.ConnectionFactory;

@MultipartConfig
@WebServlet("/AlterarGaleria")
public class AlterarGaleriaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private GaleriaDAO galeriaDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        galeriaDAO = new GaleriaDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            int id = Integer.parseInt(request.getParameter("imagem_id"));
            HttpSession sessao = request.getSession(false);

            int usuarioLogado = (Integer) sessao.getAttribute("usuarioId");

            boolean admin = "ADMIN".equals(
                    sessao.getAttribute("usuarioTipo"));

            if (!admin && !galeriaDAO.imagemPertenceAoUsuario(
                    id, usuarioLogado)) {

                response.sendError(HttpServletResponse.SC_FORBIDDEN);
                return;
            }
            String novaUrl = null;

            javaBeans.UploadBeanSeguro upl = new javaBeans.UploadBeanSeguro();
            upl.setDiretorio("uploads");
            upl.setSize(4); // 4 MB
            upl.setExtensoesPermitidas("jpg, jpeg, png, gif");
            novaUrl = upl.processarArquivo(request, getServletContext(), "url_imagem");

            if (novaUrl == null || galeriaDAO.altera(id, novaUrl) == 0) {
                response.sendRedirect("formulario_galeria.jsp?erro=naoencontrada");
                return;
            }

            response.sendRedirect("formulario_galeria.jsp?alterada=true");
        } catch (Exception e) {
            log("Erro ao alterar", e);
            response.sendRedirect("formulario_galeria.jsp?erro=alteracao");
        }
    }

    @Override
    public void destroy() {
        ConnectionFactory.fecharConexao();
        galeriaDAO = null;
        super.destroy();
    }
}
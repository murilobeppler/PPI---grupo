package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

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
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            int id = Integer.parseInt(request.getParameter("imagem_id"));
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
            response.getWriter().println("Erro: " + e.getMessage());
        }
    }

    @Override
    public void destroy() {
        ConnectionFactory.fecharConexao();
        galeriaDAO = null;
        super.destroy();
    }
}
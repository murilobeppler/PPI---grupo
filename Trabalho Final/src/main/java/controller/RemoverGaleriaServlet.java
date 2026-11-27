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
@WebServlet("/RemoverGaleria")
public class RemoverGaleriaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private GaleriaDAO galeriaDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        this.galeriaDAO = new GaleriaDAO();
    }

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idStr = request.getParameter("imagem_id");

        if (idStr != null && !idStr.isEmpty()) {
            int id = Integer.parseInt(idStr);
            if (this.galeriaDAO.remove(id) > 0) {
                response.sendRedirect("formulario_galeria.jsp?removida=true");
            } else {
                response.sendRedirect("formulario_galeria.jsp?erro=naoencontrada");
            }
        } else {
            response.sendRedirect("formulario_galeria.jsp");
        }
    }

    @Override
    public void destroy() {
        ConnectionFactory.fecharConexao();
        this.galeriaDAO = null;
        super.destroy();
    }
}
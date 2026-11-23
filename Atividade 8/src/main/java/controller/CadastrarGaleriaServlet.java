package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.GaleriaDAO;
import model.Galeria;
import util.ConnectionFactory;

@MultipartConfig
@WebServlet("/CadastrarGaleria")
public class CadastrarGaleriaServlet extends HttpServlet {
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
            Galeria galeria = new Galeria();
            galeria.setReceitaId(Integer.parseInt(request.getParameter("receita_id")));

            // Upload da foto
            javaBeans.UploadBeanSeguro upl = new javaBeans.UploadBeanSeguro();
            upl.setDiretorio("uploads");
            upl.setSize(4); // 4 MB
            upl.setExtensoesPermitidas("jpg, jpeg, png, gif");
            galeria.setUrlImagem(upl.processarArquivo(request, getServletContext(), "url_imagem"));

            galeriaDAO.adiciona(galeria);

            request.setAttribute("sucesso", true);
            request.setAttribute("mensagem", "Imagem cadastrada na galeria com sucesso.");
        } catch (Exception e){
            request.setAttribute("sucesso", false);
            request.setAttribute("mensagem", "Não foi possível cadastrar a imagem: "+e.getMessage());
        }

        request.setAttribute("voltar", "formulario_galeria.jsp");
        request.getRequestDispatcher("resultado.jsp").forward(request, response);
    }

    @Override
    public void destroy() {
        ConnectionFactory.fecharConexao();
        galeriaDAO = null;
        super.destroy();
    }
}
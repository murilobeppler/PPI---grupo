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
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        try {
            int receitaId = Integer.parseInt(request.getParameter("receita_id"));
	    HttpSession sessao = request.getSession(false);

int usuarioLogado = (Integer) sessao.getAttribute("usuarioId");

boolean admin = "ADMIN".equals(
        sessao.getAttribute("usuarioTipo"));

if (!admin && !galeriaDAO.receitaPertenceAoUsuario(
        receitaId, usuarioLogado)) {

    response.sendError(HttpServletResponse.SC_FORBIDDEN);
    return;
}

            javaBeans.UploadBeanSeguro upl = new javaBeans.UploadBeanSeguro();
            upl.setDiretorio("uploads");
            upl.setSize(4); // 4 MB por arquivo
            upl.setExtensoesPermitidas("jpg, jpeg, png, gif");
            List<String> urls = upl.processarArquivos(request, getServletContext(), "url_imagem");

            if (urls.isEmpty()) {
                throw new IllegalArgumentException("selecione pelo menos uma imagem.");
            }

            for (String url : urls) {
                Galeria galeria = new Galeria();
                galeria.setReceitaId(receitaId);
                galeria.setUrlImagem(url);
                galeriaDAO.adiciona(galeria);
            }

            request.setAttribute("sucesso", true);
            request.setAttribute("mensagem", urls.size() + " imagem(ns) cadastrada(s) na galeria com sucesso.");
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
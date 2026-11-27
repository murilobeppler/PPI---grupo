package controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.GaleriaDAO;
import dao.LojaDAO;
import dao.ReceitaDAO;
import model.Galeria;
import model.Receita;
import util.ConnectionFactory;

// Busca no banco o que a pagina inicial mostra e repassa para a pagina_inicial.jsp
@WebServlet("/inicio")
public class PaginaInicialServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private static final int QTD_PROJETOS = 2;   // cards "Projetos da comunidade"
    private static final int QTD_DESTAQUES = 5;  // lista "Lojas em destaque"

    private ReceitaDAO receitaDAO;
    private LojaDAO lojaDAO;
    private GaleriaDAO galeriaDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        receitaDAO = new ReceitaDAO();
        lojaDAO = new LojaDAO();
        galeriaDAO = new GaleriaDAO();
    }

    // retorna a primeira receita (mais recente) de 2 usuarios diferentes em "projetos da comunidade"
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            List<Receita> todas = receitaDAO.listarTodas();
            List<Receita> projetos = new ArrayList<>();
            Map<Integer, List<Galeria>> imagens = new HashMap<>();
            List<Integer> usuariosEscolhidos = new ArrayList<>();
            
            for (Receita r : todas) {
                if (projetos.size() == QTD_PROJETOS) {
                    break;
                }
                if (usuariosEscolhidos.contains(r.getUsuarioId())) {
                    continue;
                }
                List<Galeria> fotos = galeriaDAO.listarPorReceitaId(r.getId());
                if (!fotos.isEmpty()) {
                    projetos.add(r);
                    imagens.put(r.getId(), fotos);
                    usuariosEscolhidos.add(r.getUsuarioId());
                }
            }

            String tipo = request.getParameter("tipo");
            boolean filtrar = tipo != null && !tipo.isEmpty();
            List<Receita> receitas = filtrar ? receitaDAO.listarTodas(tipo) : todas;

            request.setAttribute("receitas", receitas);
            request.setAttribute("tipoSelecionado", filtrar ? tipo : "");
            request.setAttribute("projetos", projetos);
            request.setAttribute("imagens", imagens);
            request.setAttribute("lojasDestaque", lojaDAO.listarDestaques(QTD_DESTAQUES));
        } catch (Exception e) {
            request.setAttribute("erroBanco", e.getMessage());
        }
        request.getRequestDispatcher("pagina_inicial.jsp").forward(request, response);
    }

    @Override
    public void destroy() {
        ConnectionFactory.fecharConexao();
        receitaDAO = null;
        lojaDAO = null;
        galeriaDAO = null;
        super.destroy();
    }
}

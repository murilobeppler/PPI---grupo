package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.ReceitaDAO;
import model.Receita;
import util.ConnectionFactory;

@MultipartConfig
@WebServlet("/CadastrarReceita")
public class CadastrarReceitaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private ReceitaDAO receitaDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        receitaDAO = new ReceitaDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        
        try {
            Receita receita = new Receita();
            receita.setNome(request.getParameter("nome"));
            receita.setTipo(request.getParameter("tipo"));
            HttpSession sessao = request.getSession(false);

int usuarioLogado = (Integer) sessao.getAttribute("usuarioId");

boolean admin = "ADMIN".equals(
        sessao.getAttribute("usuarioTipo"));

if (admin) {
    receita.setUsuarioId(
            Integer.parseInt(request.getParameter("usuario_id")));
} else {
    receita.setUsuarioId(usuarioLogado);
}
            
            // Preco e obrigatorio
            String precoStr = request.getParameter("preco");
            if (precoStr == null || precoStr.trim().isEmpty()) {
                throw new IllegalArgumentException("o preço é obrigatório.");
            }
            double preco = Double.parseDouble(precoStr.trim().replace(',', '.'));
            if (preco < 0) {
                throw new IllegalArgumentException("o preço não pode ser negativo.");
            }
            receita.setPreco(preco);

            receita.setDescricao(request.getParameter("descricao"));
            receita.setResumo(request.getParameter("resumo"));
            receita.setMateriais(request.getParameter("materiais"));
            receita.setUrlVideo(request.getParameter("url_video"));

            javaBeans.UploadBeanSeguro upl = new javaBeans.UploadBeanSeguro();
            upl.setDiretorio("uploads");
            upl.setSize(4); // 4 MB
            upl.setExtensoesPermitidas("pdf");
            receita.setUrlPdf(upl.processarArquivo(request, getServletContext(), "url_pdf"));

            receitaDAO.adiciona(receita); // preenche id e codigo gerados pelo banco

            // Sucesso: resultado.jsp encaminha para o relatorio_receita.jsp, que mostra os dados cadastrados
            request.setAttribute("sucesso", true);
            request.setAttribute("receita", receita);
            request.setAttribute("paginaSucesso", "relatorio_receita.jsp");
        } catch (Exception e){
            request.setAttribute("sucesso", false);
            request.setAttribute("mensagem", "Não foi possível cadastrar a receita: "+e.getMessage());
        }
        request.setAttribute("voltar", "formulario_receita.jsp");
        request.getRequestDispatcher("resultado.jsp").forward(request, response);
    }

    @Override
    public void destroy() {
        ConnectionFactory.fecharConexao();
        receitaDAO = null;
        super.destroy();
    }
}

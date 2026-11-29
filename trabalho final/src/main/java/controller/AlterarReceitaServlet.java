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
@WebServlet("/AlterarReceita")
public class AlterarReceitaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private ReceitaDAO receitaDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        receitaDAO = new ReceitaDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            String codigo = request.getParameter("codigo");
            Receita receita = receitaDAO.buscarPorCodigo(codigo);
HttpSession sessao = request.getSession(false);

int usuarioLogado = (Integer) sessao.getAttribute("usuarioId");

boolean admin = "ADMIN".equals(
        sessao.getAttribute("usuarioTipo"));

if (receita != null && !admin
        && receita.getUsuarioId() != usuarioLogado) {

    response.sendError(HttpServletResponse.SC_FORBIDDEN);
    return;
}

            if (receita != null) {
                if (request.getParameter("nome") != null && !request.getParameter("nome").isEmpty())
                    receita.setNome(request.getParameter("nome"));
                if (request.getParameter("tipo") != null && !request.getParameter("tipo").isEmpty())
                    receita.setTipo(request.getParameter("tipo"));
                if (admin && request.getParameter("usuario_id") != null
        && !request.getParameter("usuario_id").isEmpty()) {

    receita.setUsuarioId(
            Integer.parseInt(request.getParameter("usuario_id")));
}
                // Preco e obrigatorio: campo vazio mantem o valor atual
                if (request.getParameter("preco") != null && !request.getParameter("preco").isEmpty()) {
                    double preco = Double.parseDouble(request.getParameter("preco").trim().replace(',', '.'));
                    if (preco < 0)
                        throw new IllegalArgumentException("o preço não pode ser negativo.");
                    receita.setPreco(preco);
                }
                if (request.getParameter("descricao") != null && !request.getParameter("descricao").isEmpty())
                    receita.setDescricao(request.getParameter("descricao"));
                if (request.getParameter("resumo") != null && !request.getParameter("resumo").isEmpty())
                    receita.setResumo(request.getParameter("resumo"));
                if (request.getParameter("materiais") != null && !request.getParameter("materiais").isEmpty())
                    receita.setMateriais(request.getParameter("materiais"));
                if (request.getParameter("url_video") != null && !request.getParameter("url_video").isEmpty())
                    receita.setUrlVideo(request.getParameter("url_video"));

                javaBeans.UploadBeanSeguro upl = new javaBeans.UploadBeanSeguro();
                upl.setDiretorio("uploads");
                upl.setSize(4); // 4 MB
                upl.setExtensoesPermitidas("pdf");
                String novoPdf = upl.processarArquivo(request, getServletContext(), "url_pdf");
                if (novoPdf != null) {
                    receita.setUrlPdf(novoPdf);
                }

                receitaDAO.altera(receita);
                request.setAttribute("sucesso", true);
                request.setAttribute("mensagem", "Receita " + codigo + " alterada com sucesso.");
            } else {
                request.setAttribute("sucesso", false);
                request.setAttribute("mensagem", "Nenhuma receita encontrada com o codigo " + codigo + ".");
            }
        } catch (Exception e) {
            request.setAttribute("sucesso", false);
            request.setAttribute("mensagem", "Nao foi possivel alterar a receita: " + e.getMessage());
        }

        request.setAttribute("voltar", "formulario_receita.jsp");
        request.getRequestDispatcher("resultado.jsp").forward(request, response);
    }

    @Override
    public void destroy(){
        ConnectionFactory.fecharConexao();
        receitaDAO = null;
        super.destroy();
    }
}
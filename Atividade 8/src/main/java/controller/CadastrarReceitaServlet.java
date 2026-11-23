package controller;

import java.io.IOException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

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
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        
        try {
            Receita receita = new Receita();
            receita.setCodigo(request.getParameter("codigo"));
            receita.setNome(request.getParameter("nome"));
            receita.setTipo(request.getParameter("tipo"));
            receita.setUsuarioId(Integer.parseInt(request.getParameter("usuario_id")));
            
            String precoStr = request.getParameter("preco");
            if(precoStr != null && !precoStr.isEmpty()) {
                receita.setPreco(Double.parseDouble(precoStr));
            }

            receita.setDescricao(request.getParameter("descricao"));
            receita.setResumo(request.getParameter("resumo"));
            receita.setMateriais(request.getParameter("materiais"));
            receita.setUrlVideo(request.getParameter("url_video"));

            // Upload seguro do PDF da receita com UploadBeanSeguro
            javaBeans.UploadBeanSeguro upl = new javaBeans.UploadBeanSeguro();
            upl.setDiretorio("uploads");
            upl.setSize(4); // 4 MB
            upl.setExtensoesPermitidas("pdf");
            receita.setUrlPdf(upl.processarArquivo(request, getServletContext(), "url_pdf"));

            String criadoEmStr = request.getParameter("criado_em");
            if (criadoEmStr != null && !criadoEmStr.isEmpty()) {
                receita.setCriadoEm(Timestamp.valueOf(LocalDateTime.parse(criadoEmStr)));
            }

            receitaDAO.adiciona(receita);

            request.setAttribute("sucesso", true);
            request.setAttribute("mensagem", "Receita cadastrada com sucesso.");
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
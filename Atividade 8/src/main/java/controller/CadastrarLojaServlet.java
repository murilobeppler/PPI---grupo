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

import dao.LojaDAO;
import model.Loja;
import util.ConnectionFactory;

@MultipartConfig
@WebServlet("/CadastrarLoja")
public class CadastrarLojaServlet extends HttpServlet {

    private LojaDAO lojaDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        lojaDAO = new LojaDAO();
    }

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        try {
            Loja novaLoja = new Loja();
            novaLoja.setUsuarioId(Integer.parseInt(request.getParameter("usuario_id")));
            novaLoja.setNome(request.getParameter("nome"));
            novaLoja.setDescricao(request.getParameter("descricao"));

            String criadoEmStr = request.getParameter("criado_em");
            if (criadoEmStr != null && !criadoEmStr.isEmpty()) {
                LocalDateTime ldt = LocalDateTime.parse(criadoEmStr);
                novaLoja.setCriadoEm(Timestamp.valueOf(ldt));
            } else {
                novaLoja.setCriadoEm(new Timestamp(System.currentTimeMillis()));
            }

            // Upload da foto
            javaBeans.UploadBeanSeguro upl = new javaBeans.UploadBeanSeguro();
            upl.setDiretorio("uploads");
            upl.setSize(4); // 4 MB
            upl.setExtensoesPermitidas("jpg, jpeg, png, gif");
            novaLoja.setFotoPerfil(upl.processarArquivo(request, getServletContext(), "foto_perfil"));

            lojaDAO.adiciona(novaLoja);

            request.setAttribute("sucesso", true);
            request.setAttribute("mensagem", "Loja cadastrada com sucesso.");
        } catch (Exception e){
            request.setAttribute("sucesso", false);
            request.setAttribute("mensagem", "Não foi possível cadastrar a loja: "+e.getMessage());
        }
        request.setAttribute("voltar", "formulario_loja.jsp");
        request.getRequestDispatcher("resultado.jsp").forward(request, response);
    }

    @Override
    public void destroy(){
        ConnectionFactory.fecharConexao();
        lojaDAO = null;
        super.destroy();
    }
}
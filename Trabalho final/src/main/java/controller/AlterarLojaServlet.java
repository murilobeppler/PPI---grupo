package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.LojaDAO;
import model.Loja;
import util.ConnectionFactory;

@MultipartConfig
@WebServlet("/AlterarLoja")
public class AlterarLojaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private LojaDAO lojaDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        lojaDAO = new LojaDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            int id = Integer.parseInt(request.getParameter("loja_id"));
            Loja loja = lojaDAO.buscarPorId(id);

            if (loja != null) {

    HttpSession sessao = request.getSession(false);

    int usuarioLogado = (Integer) sessao.getAttribute("usuarioId");

    boolean admin = "ADMIN".equals(
            sessao.getAttribute("usuarioTipo"));

    if (!admin && loja.getUsuarioId() != usuarioLogado) {
        response.sendError(HttpServletResponse.SC_FORBIDDEN);
        return;
    }

    if (admin && request.getParameter("usuario_id") != null
            && !request.getParameter("usuario_id").isEmpty()) {

        loja.setUsuarioId(
                Integer.parseInt(request.getParameter("usuario_id")));
    }

                if (request.getParameter("nome") != null && !request.getParameter("nome").isEmpty())
                    loja.setNome(request.getParameter("nome"));
                if (request.getParameter("descricao") != null && !request.getParameter("descricao").isEmpty())
                    loja.setDescricao(request.getParameter("descricao"));

                javaBeans.UploadBeanSeguro upl = new javaBeans.UploadBeanSeguro();
                upl.setDiretorio("uploads");
                upl.setSize(4); // 4 MB
                upl.setExtensoesPermitidas("jpg, jpeg, png, gif");
                String novaFoto = upl.processarArquivo(request, getServletContext(), "foto_perfil");
                if (novaFoto != null) {
                    loja.setFotoPerfil(novaFoto);
                }

                lojaDAO.altera(loja);
                response.sendRedirect("formulario_loja.jsp?alterada=true");
            } else {
                response.sendRedirect("formulario_loja.jsp?erro=naoencontrada");
            }
        } catch (Exception e) {
            log("Erro ao alterar", e);
            response.sendRedirect("formulario_loja.jsp?erro=alteracao");
        }
    }

    @Override
    public void destroy(){
        ConnectionFactory.fecharConexao();
        lojaDAO = null;
        super.destroy();
    }

}
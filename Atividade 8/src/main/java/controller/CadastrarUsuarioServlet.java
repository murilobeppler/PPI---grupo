package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.UsuarioDAO;
import model.Usuario;
import util.ConnectionFactory;

@MultipartConfig
@WebServlet("/CadastrarUsuario")
public class CadastrarUsuarioServlet extends HttpServlet {

    private UsuarioDAO usuarioDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        usuarioDAO = new UsuarioDAO();
    }

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {
            String nome = request.getParameter("nome");
            String username = request.getParameter("username");
            String email = request.getParameter("email");
            String senha = request.getParameter("senha");
            String sexo = request.getParameter("sexo");
            String contato = request.getParameter("contato");
            boolean termos = request.getParameter("aceita_termos") != null;


            // Upload da foto do usuário utilizando o beans
            javaBeans.UploadBeanSeguro upl = new javaBeans.UploadBeanSeguro();
            upl.setDiretorio("uploads");
            upl.setSize(4); // 4 MB
            upl.setExtensoesPermitidas("jpg, jpeg, png");
            String urlFotoUsuario = upl.processarArquivo(request, getServletContext(), "foto_perfil");


            Usuario novoUsuario = new Usuario();
            novoUsuario.setNome(nome);
            novoUsuario.setUsername(username);
            novoUsuario.setEmail(email);
            novoUsuario.setSenha(senha);
            novoUsuario.setSexo(sexo);
            novoUsuario.setContato(contato);
            novoUsuario.setAceitaTermos(termos);
            novoUsuario.setFotoPerfil(urlFotoUsuario);

            usuarioDAO.adiciona(novoUsuario);

            request.setAttribute("sucesso", true);
            request.setAttribute("mensagem", "Usuário cadastrado com sucesso.");

        } catch (Exception e){
            request.setAttribute("sucesso", false);
            request.setAttribute("mensagem", "Não foi possível cadastrar o usuário: "+e.getMessage());
        }
        request.setAttribute("voltar", "formulario_usuario.jsp");
        request.getRequestDispatcher("resultado.jsp").forward(request, response);
    }

    @Override
    public void destroy() {
        ConnectionFactory.fecharConexao();
        usuarioDAO = null;
        super.destroy();
    }
}

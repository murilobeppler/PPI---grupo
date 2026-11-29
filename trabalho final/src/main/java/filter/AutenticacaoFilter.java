package filter;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebFilter("/*")
public class AutenticacaoFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig)
            throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String contexto = req.getContextPath();
String caminho = req.getServletPath();

if (caminho == null || caminho.isEmpty()) {
    caminho = "/";
}
        HttpSession sessao = req.getSession(false);

        boolean logado = sessao != null
                && sessao.getAttribute("usuarioId") != null;

        boolean admin = logado
                && "ADMIN".equals(sessao.getAttribute("usuarioTipo"));

        boolean recursoVisual = caminho.startsWith("/assets/");

        if (recursoVisual) {
            chain.doFilter(request, response);
            return;
        }

        boolean paginaLogin = caminho.equals("/")
                || caminho.equals("/login.jsp");

        if (paginaLogin) {
            if (logado) {
                if (admin) {
                    resp.sendRedirect(contexto + "/admin.jsp");
                } else {
                    resp.sendRedirect(contexto + "/inicio");
                }
                return;
            }

            chain.doFilter(request, response);
            return;
        }

        boolean acessoPublico = caminho.equals("/login")
                || caminho.equals("/cadastro.jsp")
                || caminho.equals("/cadastro");

        if (acessoPublico) {
            chain.doFilter(request, response);
            return;
        }

        if (!logado) {
            resp.sendRedirect(contexto + "/login.jsp");
            return;
        }

        resp.setHeader("Cache-Control", "no-store");

        if (admin) {
            chain.doFilter(request, response);
            return;
        }

        boolean acessoUsuario = caminho.equals("/inicio")
        || caminho.equals("/contato.jsp")
        || caminho.equals("/perfil")
        || caminho.equals("/AlterarUsuario")

        || caminho.equals("/formulario_loja.jsp")
        || caminho.equals("/CadastrarLoja")
        || caminho.equals("/ConsultarLoja")
        || caminho.equals("/AlterarLoja")
        || caminho.equals("/RemoverLoja")

        || caminho.equals("/formulario_receita.jsp")
        || caminho.equals("/CadastrarReceita")
        || caminho.equals("/ConsultarReceita")
        || caminho.equals("/AlterarReceita")
        || caminho.equals("/RemoverReceita")

        || caminho.equals("/formulario_galeria.jsp")
        || caminho.equals("/CadastrarGaleria")
        || caminho.equals("/ConsultarGaleria")
        || caminho.equals("/AlterarGaleria")
        || caminho.equals("/RemoverGaleria")

        || caminho.equals("/logout")
        || caminho.equals("/uploads")
	|| caminho.startsWith("/uploads/");
        if (acessoUsuario) {
            chain.doFilter(request, response);
        } else {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
        }
    }

    @Override
    public void destroy() {
    }
}
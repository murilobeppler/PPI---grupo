package controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import javaBeans.UploadBeanSeguro;

@WebServlet("/uploads/*")
public class ArquivoUploadServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String caminho = request.getPathInfo();
        if (caminho == null || caminho.length() <= 1) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        String nome = new File(caminho).getName();
        File arquivo = new File(UploadBeanSeguro.pastaUploads(), nome);
        if (!arquivo.isFile()) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        String tipo = getServletContext().getMimeType(nome);
        response.setContentType(tipo != null ? tipo : "application/octet-stream");
        response.setContentLengthLong(arquivo.length());
        Files.copy(arquivo.toPath(), response.getOutputStream());
    }
}

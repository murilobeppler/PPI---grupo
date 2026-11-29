package javaBeans;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;

public class UploadBeanSeguro {
    // Pasta FISICA onde os arquivos ficam: fora da pasta da aplicacao, para nao serem
    // apagados quando o Tomcat publica o .war de novo. Fica em <Tomcat>/criarte_uploads
    // (ou na pasta do usuario, se nao estiver rodando no Tomcat).
    // O banco guarda "uploads/<arquivo>" e o ArquivoUploadServlet (/uploads/*) entrega o arquivo.
    public static File pastaUploads() {
        String base = System.getProperty("catalina.base", System.getProperty("user.home"));
        File pasta = new File(base, "criarte_uploads");
        if (!pasta.exists()) {
            pasta.mkdirs();
        }
        return pasta;
    }

    private String diretorio = "uploads";
    private String filename;

    //private static int KB = 1024;
    private static int MB = 1024 * 1024;
    private int size; // Muda o tamanho do MB
    private String extensoesPermitidas;

    private String erro = null;

    public String getDiretorio() { return diretorio; }
    public String getFilename() { return filename; }
    public int getSize() { return size; }
    public String getExtensoesPermitidas() { return extensoesPermitidas; }
    public String getErro() { return erro; }

    public void setDiretorio(String diretorio) { this.diretorio = diretorio; }
    public void setSize(int size) { this.size = size; }

    public void setErro(String erro) { this.erro = erro; }
    public void setExtensoesPermitidas(String eP) { this.extensoesPermitidas = eP; }


    // Metodo para usar o UploadBeanSeguro com os Servlets e o BD
    public boolean doPartUpload(Part part, ServletContext context) {
        if (part == null || part.getSize() == 0) {
            return false;
        }

        if (part.getSize() > (long) getSize() * MB) {
            setErro("Tamanho excedido (máximo " + getSize() + " MB)");
            return false;
        }

        String submittedName = part.getSubmittedFileName();
        if (submittedName == null || submittedName.isEmpty()) {
            return false;
        }

        filename = (new File(submittedName)).getName();

        if (!isPermission(filename)) {
            setErro("Arquivo não permitido. Extensões aceitas: " + extensoesPermitidas);
            return false;
        }
        try {
            String path = pastaUploads().getAbsolutePath();
            filename = System.currentTimeMillis() + "_" + System.nanoTime() % 100000 + "_" + filename;
            part.write(path + File.separator + filename);
            return true;
        } catch (Exception e) {
            setErro("Uma exceção ocorreu: " + e.getMessage());
            return false;
        }
    }

    // Processa o campo de arquivo da requisição (evita repetição de código nos Servlets)
    public String processarArquivo(HttpServletRequest request, ServletContext context, String nomeCampo) throws Exception {
        if (request.getContentType() == null || !request.getContentType().startsWith("multipart/form-data")) {
            return null;
        }
        Part part = request.getPart(nomeCampo);
        if (part == null || part.getSize() == 0) {
            return null;
        }
        if (doPartUpload(part, context)) {
            return getDiretorio() + "/" + getFilename();
        }
        throw new RuntimeException(getErro());
    }

    // Processa um campo com varios arquivos (<input type="file" multiple>).
    // Valida TODOS antes de salvar: se um for invalido, nenhum e gravado.
    // Retorna a lista de caminhos salvos (vazia se nenhum arquivo foi enviado).
    public List<String> processarArquivos(HttpServletRequest request, ServletContext context, String nomeCampo) throws Exception {
        List<String> caminhos = new ArrayList<>();
        if (request.getContentType() == null || !request.getContentType().startsWith("multipart/form-data")) {
            return caminhos;
        }

        List<Part> arquivos = new ArrayList<>();
        for (Part part : request.getParts()) {
            if (nomeCampo.equals(part.getName()) && part.getSize() > 0
                    && part.getSubmittedFileName() != null && !part.getSubmittedFileName().isEmpty()) {
                arquivos.add(part);
            }
        }

        for (Part part : arquivos) {
            String nome = new File(part.getSubmittedFileName()).getName();
            if (part.getSize() > (long) getSize() * MB) {
                throw new RuntimeException("Arquivo " + nome + ": tamanho excedido (máximo " + getSize() + " MB)");
            }
            if (!isPermission(nome)) {
                throw new RuntimeException("Arquivo " + nome + " não permitido. Extensões aceitas: " + extensoesPermitidas);
            }
        }

        for (Part part : arquivos) {
            if (!doPartUpload(part, context)) {
                throw new RuntimeException(getErro());
            }
            caminhos.add(getDiretorio() + "/" + getFilename());
        }
        return caminhos;
    }

    // Verifica a extensão do arquivo, "png, jpeg, ..."
    public boolean isPermission(String fileName) {
        String lowerCaseName = fileName.toLowerCase();
        StringTokenizer st = new StringTokenizer(extensoesPermitidas, " ,");
        while (st.hasMoreTokens()) {
            if (lowerCaseName.endsWith("." + st.nextToken()))
                return true;
        }
        return false;
    }
}
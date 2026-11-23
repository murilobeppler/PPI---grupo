package javaBeans;

import java.io.File;
import java.util.StringTokenizer;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;

public class UploadBeanSeguro {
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
            String path = context.getRealPath("") + File.separator + getDiretorio();
            File dir = new File(path);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            filename = System.currentTimeMillis() + "_" + filename;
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
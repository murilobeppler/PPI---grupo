package util;

import org.mindrot.jbcrypt.BCrypt;
import java.nio.charset.StandardCharsets;

public class SenhaUtil {

    public static String gerarHash(String senha) {
        if (senha == null || senha.isEmpty()
                || senha.getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new IllegalArgumentException("Senha inválida.");
        }

        return BCrypt.hashpw(senha, BCrypt.gensalt(12));
    }

    public static boolean verificarSenha(String senha, String hash) {
        if (senha == null || hash == null
                || senha.getBytes(StandardCharsets.UTF_8).length > 72) {
            return false;
        }

        try {
            return BCrypt.checkpw(senha, hash);
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
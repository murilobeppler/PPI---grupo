package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Usuario;
import util.ConnectionFactory;

public class UsuarioDAO {

    private Connection connection;

    public UsuarioDAO() {
        this.connection = ConnectionFactory.getConnection();
    }

    // Função de cadastrar
    public void adiciona(Usuario usuario) {
        String query = "SELECT ativo FROM criarte.usuario WHERE usuario_id=?";
        String sql = "INSERT INTO criarte.usuario (nome, email, username, senha, sexo, contato, aceita_termos, foto_perfil) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        String sql2 = "UPDATE criarte.usuario SET nome=?,email=?, username=?, senha=?, sexo=?, contato=?, aceita_termos=?, foto_perfil=? WHERE id=?";
        try(PreparedStatement stmtI = connection.prepareStatement(query)) {
            stmtI.setInt(1, usuario.getId());
            try(ResultSet rs = stmtI.executeQuery()) {
                if (rs.next()) {
                    boolean isAtivo = rs.getBoolean("ativo");
                    if (!isAtivo) {
                        try (PreparedStatement stmtUpdate = connection.prepareStatement(sql2)) {
                            stmtUpdate.setString(1, usuario.getNome());
                            stmtUpdate.setString(2, usuario.getEmail());
                            stmtUpdate.setString(3, usuario.getUsername());
                            stmtUpdate.setString(4, usuario.getSenha());
                            stmtUpdate.setString(5, usuario.getSexo());
                            stmtUpdate.setString(6, usuario.getContato());
                            stmtUpdate.setBoolean(7, usuario.isAceitaTermos());
                            stmtUpdate.setString(8, usuario.getFotoPerfil());

                            stmtUpdate.execute();
                        }
                    } else {
                        throw new RuntimeException("ID ja cadastrado");
                    }
                } else {
                    try (PreparedStatement stmt = connection.prepareStatement(sql)) {
                        stmt.setString(1, usuario.getNome());
                        stmt.setString(2, usuario.getEmail());
                        stmt.setString(3, usuario.getUsername());
                        stmt.setString(4, usuario.getSenha());
                        stmt.setString(5, usuario.getSexo());
                        stmt.setString(6, usuario.getContato());
                        stmt.setBoolean(7, usuario.isAceitaTermos());
                        stmt.setString(8, usuario.getFotoPerfil());

                        stmt.execute();
                    }catch (SQLException e) {
                        throw new RuntimeException("Erro ao inserir: " + e.getMessage());
                    }
                }
            }catch (SQLException e) {
                throw new RuntimeException("Erro ao inserir: " + e.getMessage());
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir: " + e.getMessage());
        }
    }

    // Função de alterar (somente ativos)
    public void altera(Usuario usuario) {
        String sql = "UPDATE criarte.usuario SET nome=?, username=?, senha=?, sexo=?, contato=?, foto_perfil=? WHERE id=? AND ativo = TRUE";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getUsername());
            stmt.setString(3, usuario.getSenha());
            stmt.setString(4, usuario.getSexo());
            stmt.setString(5, usuario.getContato());
            stmt.setString(6, usuario.getFotoPerfil());
            stmt.setInt(7, usuario.getId());

            stmt.executeUpdate();
            stmt.close();

            System.out.println("Usuário alterado com sucesso!");
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao alterar: " + e.getMessage());
        }
    }

    // Função de consulta por id (somente ativos)
    public Usuario buscarPorId(int id) {
        String sql = "SELECT * FROM criarte.usuario WHERE id = ? AND ativo = TRUE";
        Usuario usuario = null;

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                usuario = new Usuario();
                usuario.setId(rs.getInt("id"));
                usuario.setNome(rs.getString("nome"));
                usuario.setEmail(rs.getString("email"));
                usuario.setUsername(rs.getString("username"));
                usuario.setSenha(rs.getString("senha"));
                usuario.setTipo(rs.getString("tipo"));
                usuario.setSexo(rs.getString("sexo"));
                usuario.setContato(rs.getString("contato"));
                usuario.setFotoPerfil(rs.getString("foto_perfil"));
                usuario.setAtivo(rs.getBoolean("ativo"));
            }

            rs.close();
            stmt.close();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao consultar por ID: " + e.getMessage());
        }

        return usuario;
    }

    public Usuario buscarPorEmail(String email) {
    String sql = "SELECT * FROM criarte.usuario WHERE email = ? AND ativo = TRUE";
    Usuario usuario = null;

    try {
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, email);

        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            usuario = new Usuario();
            usuario.setId(rs.getInt("id"));
            usuario.setNome(rs.getString("nome"));
            usuario.setEmail(rs.getString("email"));
            usuario.setUsername(rs.getString("username"));
            usuario.setSenha(rs.getString("senha"));
            usuario.setTipo(rs.getString("tipo"));
            usuario.setSexo(rs.getString("sexo"));
            usuario.setContato(rs.getString("contato"));
            usuario.setFotoPerfil(rs.getString("foto_perfil"));
            usuario.setAtivo(rs.getBoolean("ativo"));
        }

        rs.close();
        stmt.close();

    } catch (SQLException e) {
        throw new RuntimeException("Erro ao consultar por email: " + e.getMessage());
    }

    return usuario;
}

    // Função de remover (flag) - usuário continua no banco de dados, mas inativo
    public void remove(int id) {
        String sqlUsuario = "UPDATE criarte.usuario SET ativo = FALSE WHERE id=?";
        String sqlLoja = "UPDATE criarte.loja SET ativo = FALSE WHERE usuario_id=?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sqlUsuario);
            stmt.setInt(1, id);
            stmt.executeUpdate();
            stmt.close();

            stmt = connection.prepareStatement(sqlLoja);
            stmt.setInt(1, id);
            stmt.executeUpdate();
            stmt.close();

            System.out.println("Usuário desativado com sucesso!");
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao remover: " + e.getMessage());
        }
    }
}

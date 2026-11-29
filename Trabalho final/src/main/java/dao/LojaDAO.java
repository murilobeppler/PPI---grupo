package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Loja;
import util.ConnectionFactory;

public class LojaDAO {

    private Connection connection;

    public LojaDAO() {
        this.connection = ConnectionFactory.getConnection();
    }

    // Função de cadastrar
    public void adiciona(Loja loja) {
        String query = "SELECT ativo FROM criarte.loja WHERE usuario_id=?";
        String sql = "INSERT INTO criarte.loja (usuario_id, nome, descricao, foto_perfil) VALUES (?, ?, ?, ?)";
        String sql2 = "UPDATE criarte.loja SET nome=?, descricao=?, foto_perfil=?, ativo=? WHERE usuario_id=?";
        try (PreparedStatement stmtI = connection.prepareStatement(query)){
            stmtI.setInt(1, loja.getUsuarioId());
            try(ResultSet rs = stmtI.executeQuery()) {
                if (rs.next()) {
                    boolean isAtivo = rs.getBoolean("ativo");
                    if (!isAtivo) {
                        try (PreparedStatement stmtUpdate = connection.prepareStatement(sql2)) {
                            stmtUpdate.setString(1, loja.getNome());
                            stmtUpdate.setString(2, loja.getDescricao());
                            stmtUpdate.setString(3, loja.getFotoPerfil());
                            stmtUpdate.setBoolean(4, true);
                            stmtUpdate.setInt(5, loja.getUsuarioId());
                            stmtUpdate.executeUpdate();
                        }
                    }else{
                        throw new RuntimeException("Usuario ja possui loja ativa");
                    }
                }
                else{
                    try(PreparedStatement stmt = connection.prepareStatement(sql)) {
                        stmt.setInt(1, loja.getUsuarioId());
                        stmt.setString(2, loja.getNome());
                        stmt.setString(3, loja.getDescricao());
                        stmt.setString(4, loja.getFotoPerfil());

                        stmt.execute();
                    }catch (SQLException e) {
                        throw new RuntimeException("Erro ao cadastrar à loja: " + e.getMessage());
                    }
                }
            } catch (SQLException e) {
                throw new RuntimeException("Erro ao cadastrar à loja: " + e.getMessage());
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao cadastrar a loja: " + e.getMessage());
        }
    }

    // Função de alterar (somente ativos)
    public void altera(Loja loja) {
        String sql = "UPDATE criarte.loja SET usuario_id=?, nome=?, descricao=?, foto_perfil=? WHERE id=? AND ativo = TRUE";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setInt(1, loja.getUsuarioId());
            stmt.setString(2, loja.getNome());
            stmt.setString(3, loja.getDescricao());
            stmt.setString(4, loja.getFotoPerfil());
            stmt.setInt(5, loja.getId());

            stmt.executeUpdate();
            stmt.close();

            System.out.println("Loja alterada com sucesso!");
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao alterar loja: " + e.getMessage());
        }
    }

    // Função de consulta por id (somente ativos)
    public Loja buscarPorId(int id) {
        String sql = "SELECT * FROM criarte.loja WHERE id = ? AND ativo = TRUE";
        Loja loja = null;

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                loja = montar(rs);
            }

            rs.close();
            stmt.close();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar loja: " + e.getMessage());
        }

        return loja;
    }

    // Função de remover (flag) - loja continua no banco de dados, mas inativa
    public void remove(int id) {
        String sql = "UPDATE criarte.loja SET ativo = FALSE WHERE id=?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, id);

            stmt.executeUpdate();
            stmt.close();

            System.out.println("Loja desativada com sucesso!");
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao remover loja: " + e.getMessage());
        }
    }

    // Função de listar as lojas em destaque (ativas e mais receitas)
    public List<Loja> listarDestaques(int limite) {
        String sql = "SELECT l.*, COUNT(r.id) AS qtd_receitas "
                + "FROM criarte.loja l "
                + "JOIN criarte.usuario u ON u.id = l.usuario_id "
                + "LEFT JOIN criarte.receita r ON r.usuario_id = l.usuario_id "
                + "WHERE l.ativo = TRUE AND u.ativo = TRUE "
                + "GROUP BY l.id "
                + "ORDER BY qtd_receitas DESC, l.nome LIMIT ?";
        List<Loja> lojas = new ArrayList<>();

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, limite);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Loja loja = montar(rs);
                loja.setQtdReceitas(rs.getInt("qtd_receitas"));
                lojas.add(loja);
            }

            rs.close();
            stmt.close();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar lojas em destaque: " + e.getMessage());
        }

        return lojas;
    }

    public List<Loja> listarPorUsuario(int usuarioId) {

        String sql = "SELECT * FROM criarte.loja "
                + "WHERE usuario_id = ? AND ativo = TRUE "
                + "ORDER BY nome";

        List<Loja> lojas = new ArrayList<>();

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, usuarioId);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lojas.add(montar(rs));
            }

            rs.close();
            stmt.close();

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Erro ao listar lojas: " + e.getMessage());
        }

        return lojas;
    }

    // Monta um objeto Loja
    private Loja montar(ResultSet rs) throws SQLException {
        Loja loja = new Loja();
        loja.setId(rs.getInt("id"));
        loja.setUsuarioId(rs.getInt("usuario_id"));
        loja.setNome(rs.getString("nome"));
        loja.setDescricao(rs.getString("descricao"));
        loja.setFotoPerfil(rs.getString("foto_perfil"));
        loja.setAtivo(rs.getBoolean("ativo"));
        loja.setCriadoEm(rs.getTimestamp("criado_em"));
        return loja;
    }

    public List<Loja> listarTodas() {
        String sql = "SELECT * FROM criarte.loja WHERE ativo = TRUE ORDER BY nome";
        List<Loja> lojas = new ArrayList<>();
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lojas.add(montar(rs));
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar lojas: " + e.getMessage());
        }
        return lojas;
    }
}

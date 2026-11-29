package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import model.Receita;
import util.ConnectionFactory;

public class ReceitaDAO {

    private Connection connection;

    public ReceitaDAO() {
        this.connection = ConnectionFactory.getConnection();
    }

    // Função de cadastrar
    public String adiciona(Receita receita) {
        String sql = "INSERT INTO criarte.receita (usuario_id, nome, tipo, preco, descricao, resumo, materiais, url_video, url_pdf) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            stmt.setInt(1, receita.getUsuarioId());
            stmt.setString(2, receita.getNome());
            stmt.setString(3, receita.getTipo());
            stmt.setDouble(4, receita.getPreco());
            stmt.setString(5, receita.getDescricao());
            stmt.setString(6, receita.getResumo());
            stmt.setString(7, receita.getMateriais());
            stmt.setString(8, receita.getUrlVideo());
            stmt.setString(9, receita.getUrlPdf());

            stmt.executeUpdate();

            // id gerado pelo AUTO_INCREMENT
            ResultSet chaves = stmt.getGeneratedKeys();
            if (chaves.next()) {
                receita.setId(chaves.getInt(1));
            }
            chaves.close();
            stmt.close();

            // código gerado pelo trigger
            PreparedStatement busca = connection.prepareStatement("SELECT codigo FROM criarte.receita WHERE id = ?");
            busca.setInt(1, receita.getId());
            ResultSet rs = busca.executeQuery();
            if (rs.next()) {
                receita.setCodigo(rs.getString("codigo"));
            }
            rs.close();
            busca.close();

            System.out.println("Receita inserida com sucesso! Código: " + receita.getCodigo());
            return receita.getCodigo();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao cadastrar receita: " + e.getMessage());
        }
    }

    // Função de alterar (pelo código)
    public void altera(Receita receita) {
        String sql = "UPDATE criarte.receita SET usuario_id=?, nome=?, tipo=?, preco=?, descricao=?, resumo=?, materiais=?, url_video=?, url_pdf=? WHERE codigo=?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setInt(1, receita.getUsuarioId());
            stmt.setString(2, receita.getNome());
            stmt.setString(3, receita.getTipo());
            stmt.setDouble(4, receita.getPreco());
            stmt.setString(5, receita.getDescricao());
            stmt.setString(6, receita.getResumo());
            stmt.setString(7, receita.getMateriais());
            stmt.setString(8, receita.getUrlVideo());
            stmt.setString(9, receita.getUrlPdf());
            stmt.setString(10, receita.getCodigo());

            stmt.executeUpdate();
            stmt.close();

            System.out.println("Receita alterada com sucesso!");
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao alterar receita: " + e.getMessage());
        }
    }

    // Função de consulta por código
    public Receita buscarPorCodigo(String codigo) {
        String sql = "SELECT * FROM criarte.receita WHERE codigo = ?";
        Receita receita = null;

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, codigo);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                receita = montar(rs);
            }

            rs.close();
            stmt.close();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar receita: " + e.getMessage());
        }

        return receita;
    }

    // Função de remover (pelo código)
    public void remove(String codigo) {
        String sql = "DELETE FROM criarte.receita WHERE codigo=?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, codigo);

            stmt.executeUpdate();
            stmt.close();

            System.out.println("Receita removida com sucesso!");
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao remover receita: " + e.getMessage());
        }
    }

    // Função de listar todas
    public List<Receita> listarTodas() {
        return listarTodas(null);
    }

    // Função de listar todas de um tipo
    public List<Receita> listarTodas(String tipo) {
        boolean filtrar = tipo != null && !tipo.isEmpty();
        String sql = "SELECT r.*, COALESCE(l.nome, u.username) AS criador "
                + "FROM criarte.receita r "
                + "JOIN criarte.usuario u ON u.id = r.usuario_id "
                + "LEFT JOIN criarte.loja l ON l.usuario_id = u.id AND l.ativo = TRUE "
                + "WHERE u.ativo = TRUE "
                + (filtrar ? "AND r.tipo = ? " : "")
                + "ORDER BY r.criado_em DESC, r.id DESC";
        List<Receita> receitas = new ArrayList<>();

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            if (filtrar) {
                stmt.setString(1, tipo);
            }

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Receita receita = montar(rs);
                receita.setCriador(rs.getString("criador"));
                receitas.add(receita);
            }

            rs.close();
            stmt.close();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar receitas: " + e.getMessage());
        }

        return receitas;
    }

    // Função de remover todas
    public int removerTodas() {
        String sql = "DELETE FROM criarte.receita";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);

            int removidas = stmt.executeUpdate();
            stmt.close();

            return removidas;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao remover todas as receitas: " + e.getMessage());
        }
    }

public List<Receita> listarPorUsuario(int usuarioId) {

    String sql = "SELECT * FROM criarte.receita "
            + "WHERE usuario_id = ? ORDER BY nome";

    List<Receita> receitas = new ArrayList<>();

    try {
        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setInt(1, usuarioId);

        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            receitas.add(montar(rs));
        }

        rs.close();
        stmt.close();

    } catch (SQLException e) {
        throw new RuntimeException(
                "Erro ao listar receitas: " + e.getMessage());
    }

    return receitas;
}

    // Monta um objeto Receita
    private Receita montar(ResultSet rs) throws SQLException {
        Receita receita = new Receita();
        receita.setId(rs.getInt("id"));
        receita.setUsuarioId(rs.getInt("usuario_id"));
        receita.setCodigo(rs.getString("codigo"));
        receita.setNome(rs.getString("nome"));
        receita.setTipo(rs.getString("tipo"));
        receita.setPreco(rs.getDouble("preco"));
        receita.setDescricao(rs.getString("descricao"));
        receita.setResumo(rs.getString("resumo"));
        receita.setMateriais(rs.getString("materiais"));
        receita.setUrlVideo(rs.getString("url_video"));
        receita.setUrlPdf(rs.getString("url_pdf"));
        receita.setCriadoEm(rs.getTimestamp("criado_em"));
        return receita;
    }
}

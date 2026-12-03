import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProdutosDAO {

    Connection conn;
    PreparedStatement prep;
    ResultSet resultset;
    ArrayList<ProdutosDTO> listagem = new ArrayList<>();

    public void cadastrarProduto(ProdutosDTO produto) {

        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";

        try (Connection conexao = new conectaDAO().connectDB()) {

            if (conexao == null) {
                throw new SQLException("Falha na conexão");
            }

            try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

                stmt.setString(1, produto.getNome());
                stmt.setInt(2, produto.getValor());
                stmt.setString(3, produto.getStatus());

                stmt.executeUpdate();
            }

        } catch (SQLException erro) {
            throw new RuntimeException("Erro ao cadastrar produto", erro);
        }
    }

    public ArrayList<ProdutosDTO> listarProdutos() {

    ArrayList<ProdutosDTO> lista = new ArrayList<>();

    String sql = "SELECT * FROM produtos";

    try (Connection conexao = new conectaDAO().connectDB()) {

        if (conexao == null) {
            throw new SQLException("Falha na conexão");
        }

        try (PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                ProdutosDTO produto = new ProdutosDTO();

                produto.setId(rs.getInt("id"));
                produto.setNome(rs.getString("nome"));
                produto.setValor(rs.getInt("valor"));
                produto.setStatus(rs.getString("status"));

                lista.add(produto);
            }
        }

    } catch (SQLException erro) {
        throw new RuntimeException(
            "Erro ao listar produtos", erro);
    }

    return lista;
}
    public void venderProduto(int id) {

    String sql = "UPDATE produtos SET status = 'Vendido' "
               + "WHERE id = ? AND status = 'A Venda'";

    try (Connection conexao = new conectaDAO().connectDB()) {

        if (conexao == null) {
            throw new SQLException("Falha na conexão");
        }

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas == 0) {
                throw new SQLException(
                    "Produto inexistente ou já vendido");
            }
        }

    } catch (SQLException erro) {
        throw new RuntimeException(
            "Erro ao vender produto", erro);
    }
}
    public ArrayList<ProdutosDTO> listarProdutosVendidos() {

    ArrayList<ProdutosDTO> lista = new ArrayList<>();

    String sql = "SELECT * FROM produtos WHERE status = 'Vendido'";

    try (Connection conexao = new conectaDAO().connectDB()) {

        if (conexao == null) {
            throw new SQLException("Falha na conexão");
        }

        try (PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                ProdutosDTO produto = new ProdutosDTO();

                produto.setId(rs.getInt("id"));
                produto.setNome(rs.getString("nome"));
                produto.setValor(rs.getInt("valor"));
                produto.setStatus(rs.getString("status"));

                lista.add(produto);
            }
        }

    } catch (SQLException erro) {
        throw new RuntimeException(
            "Erro ao listar produtos vendidos", erro);
    }

    return lista;
}
}
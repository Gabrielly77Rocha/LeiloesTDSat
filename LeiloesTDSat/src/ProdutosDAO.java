import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ProdutosDAO {

    private Connection conn;
    private PreparedStatement pstm;
    private ResultSet rs;
    private ArrayList<ProdutosDTO> lista;

    // 🔹 CONSTRUTOR — abre a conexão
    public ProdutosDAO() {
        conn = new conectaDAO().connectDB();
    }

    // 🔹 ATIVIDADE 2 — CADASTRAR PRODUTO
    public void cadastrarProduto(ProdutosDTO produto) {

        if (conn == null) {
            JOptionPane.showMessageDialog(null, "Erro: conexão com o banco não estabelecida.");
            return;
        }

        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";

        try {
            pstm = conn.prepareStatement(sql);
            pstm.setString(1, produto.getNome());
            pstm.setInt(2, produto.getValor());
            pstm.setString(3, produto.getStatus());

            pstm.executeUpdate();
            pstm.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar produto:\n" + e.getMessage());
        }
    }

    // 🔹 ATIVIDADE 2 — LISTAR PRODUTOS
    public ArrayList<ProdutosDTO> listarProdutos() {

        lista = new ArrayList<>();

        if (conn == null) {
            JOptionPane.showMessageDialog(null, "Erro: conexão com o banco não estabelecida.");
            return lista;
        }

        String sql = "SELECT * FROM produtos";

        try {
            pstm = conn.prepareStatement(sql);
            rs = pstm.executeQuery();

            while (rs.next()) {
                ProdutosDTO produto = new ProdutosDTO();
                produto.setId(rs.getInt("id"));
                produto.setNome(rs.getString("nome"));
                produto.setValor(rs.getInt("valor"));
                produto.setStatus(rs.getString("status"));

                lista.add(produto);
            }

            rs.close();
            pstm.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao listar produtos:\n" + e.getMessage());
        }

        return lista;
    }

    // 🔹 ATIVIDADE 3 — VENDER PRODUTO
    public void venderProduto(int id) {

        if (conn == null) {
            JOptionPane.showMessageDialog(null, "Erro: conexão com o banco não estabelecida.");
            return;
        }

        String sql = "UPDATE produtos SET status = 'Vendido' WHERE id = ?";

        try {
            pstm = conn.prepareStatement(sql);
            pstm.setInt(1, id);
            pstm.executeUpdate();
            pstm.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao vender produto:\n" + e.getMessage());
        }
    }

    // 🔹 ATIVIDADE 3 — LISTAR PRODUTOS VENDIDOS
    public ArrayList<ProdutosDTO> listarProdutosVendidos() {

        lista = new ArrayList<>();

        if (conn == null) {
            JOptionPane.showMessageDialog(null, "Erro: conexão com o banco não estabelecida.");
            return lista;
        }

        String sql = "SELECT * FROM produtos WHERE status = 'Vendido'";

        try {
            pstm = conn.prepareStatement(sql);
            rs = pstm.executeQuery();

            while (rs.next()) {
                ProdutosDTO produto = new ProdutosDTO();
                produto.setId(rs.getInt("id"));
                produto.setNome(rs.getString("nome"));
                produto.setValor(rs.getInt("valor"));
                produto.setStatus(rs.getString("status"));

                lista.add(produto);
            }

            rs.close();
            pstm.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao listar produtos vendidos:\n" + e.getMessage());
        }

        return lista;
    }
}

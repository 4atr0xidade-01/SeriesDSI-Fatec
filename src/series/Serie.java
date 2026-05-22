package series;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class Serie {

    private int id;
    private String nome;
    private String genero;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public ArrayList<Serie> listarSeries() {
        ArrayList<Serie> lista = new ArrayList<>();
        String query = "SELECT id, nome, genero FROM serie ORDER BY nome";

        try (Connection con = new Conexao().openConnection();
             PreparedStatement stmt = con.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Serie serie = new Serie();
                serie.setId(rs.getInt("id"));
                serie.setNome(rs.getString("nome"));
                serie.setGenero(rs.getString("genero"));
                lista.add(serie);
            }
        } catch (Exception e) {
            System.out.println("Erro ao listar series: " + e.getMessage());
        }

        return lista;
    }

    public boolean buscarPorId(int id) {
        String query = "SELECT id, nome, genero FROM serie WHERE id = ?";

        try (Connection con = new Conexao().openConnection();
             PreparedStatement stmt = con.prepareStatement(query)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (!rs.next()) {
                    return false;
                }

                setId(rs.getInt("id"));
                setNome(rs.getString("nome"));
                setGenero(rs.getString("genero"));
                return true;
            }
        } catch (Exception e) {
            System.out.println("Erro ao buscar serie: " + e.getMessage());
            return false;
        }
    }

    public boolean criar(String nome, String genero) {
        String query = "INSERT INTO serie (nome, genero) VALUES (?, ?)";

        try (Connection con = new Conexao().openConnection();
             PreparedStatement stmt = con.prepareStatement(query)) {

            stmt.setString(1, nome);
            stmt.setString(2, genero);
            stmt.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Erro ao inserir serie: " + e.getMessage());
            return false;
        }
    }

    public boolean atualizar(int id, String nome, String genero) {
        String query = "UPDATE serie SET nome = ?, genero = ? WHERE id = ?";

        try (Connection con = new Conexao().openConnection();
             PreparedStatement stmt = con.prepareStatement(query)) {

            stmt.setString(1, nome);
            stmt.setString(2, genero);
            stmt.setInt(3, id);
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Erro ao atualizar serie: " + e.getMessage());
            return false;
        }
    }

    public boolean excluir(int id) {
        String query = "DELETE FROM serie WHERE id = ?";

        try (Connection con = new Conexao().openConnection();
             PreparedStatement stmt = con.prepareStatement(query)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Erro ao excluir serie: " + e.getMessage());
            return false;
        }
    }
}

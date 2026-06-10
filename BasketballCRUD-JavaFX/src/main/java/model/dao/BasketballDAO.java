package model.dao;

import java.sql.*;
import java.util.ArrayList;
import model.Conexao;
import model.dto.BasketballDTO;

public class BasketballDAO {

    public ArrayList<BasketballDTO> selectBasketball() {
        String sql = "SELECT * FROM jogador";
        ArrayList<BasketballDTO> lista = new ArrayList<>();

        try (Connection c = new Conexao().conectaBD();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                BasketballDTO dto = new BasketballDTO();
                dto.setId(rs.getInt("id"));
                dto.setNome(rs.getString("nome"));
                dto.setTime(rs.getString("time"));
                dto.setPosicao(rs.getString("posicao"));
                dto.setPontosPorJogo(rs.getDouble("pontos_por_jogo"));
                lista.add(dto);
            }

        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        return lista;
    }

    public void insertBasketball(BasketballDTO jogador) {
        String sql = "INSERT INTO jogador (nome, time, posicao, pontos_por_jogo) VALUES (?, ?, ?, ?)";
        try(Connection c = new Conexao().conectaBD(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, jogador.getNome());
            ps.setString(2, jogador.getTime());
            ps.setString(3, jogador.getPosicao());
            ps.setDouble(4, jogador.getPontosPorJogo());
            ps.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateBasketball(BasketballDTO jogador) {
        String sql = "UPDATE jogador SET nome=?, time=?, posicao=?, pontos_por_jogo=? WHERE id=?";
        try(Connection c = new Conexao().conectaBD(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, jogador.getNome());
            ps.setString(2, jogador.getTime());
            ps.setString(3, jogador.getPosicao());
            ps.setDouble(4, jogador.getPontosPorJogo());
            ps.setInt(5, jogador.getId());
            ps.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteBasketball(BasketballDTO jogador) {
        String sql = "DELETE FROM jogador WHERE id=?";
        try(Connection c = new Conexao().conectaBD(); PreparedStatement ps = c.prepareStatement(sql)){
            ps.setInt(1, jogador.getId());
            ps.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

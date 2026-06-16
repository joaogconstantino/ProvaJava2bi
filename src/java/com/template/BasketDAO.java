package com.template;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

public class BasketDAO {

    private static final Logger logger = Logger.getLogger(BasketDAO.class.getName());

    public void cadastrarJogador(BasketDTO jogador)
    {
        String sql = "INSERT INTO jogador (nome, posicao, pontos_por_jogo, time) VALUES (?,?,?,?)";

        try (Connection c = new Conexao().conectBd(); PreparedStatement ps = c.prepareStatement(sql)){

            ps.setString(1, jogador.getNome());
            ps.setString(2, jogador.getPosicao());
            ps.setDouble(3, jogador.getPontosPorJogo());
            ps.setString(4, jogador.getTime());
            ps.executeUpdate();
        }catch (SQLException ex){
            logger.log(Level.SEVERE, null, ex);
        }
    }

    public ArrayList<BasketDTO> listarJogadores()
    {
        ArrayList<BasketDTO> listaJogadores = new ArrayList<>();
        String sql = "SELECT * FROM jogador ORDER BY id ASC";

        try (Connection c = new Conexao().conectBd(); 
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery();){

            while(rs.next())
            {
                BasketDTO jogador = new BasketDTO();
                jogador.setId(rs.getInt("id"));
                jogador.setNome(rs.getString("nome"));
                jogador.setPosicao(rs.getString("posicao"));
                jogador.setPontosPorJogo(rs.getDouble("pontos_por_jogo"));
                jogador.setTime(rs.getString("time"));
                listaJogadores.add(jogador);
            }
        }catch (SQLException ex){
            logger.log(Level.SEVERE, null, ex);
        }

        return listaJogadores;
    }

    public void editarJogador(BasketDTO jogador)
    {
        String sql = "UPDATE jogador SET nome=?, posicao=?, pontos_por_jogo=?, time=? WHERE id=?";

        try (Connection c = new Conexao().conectBd(); PreparedStatement ps = c.prepareStatement(sql);)
        {
            ps.setString(1, jogador.getNome());
            ps.setString(2, jogador.getPosicao());
            ps.setDouble(3, jogador.getPontosPorJogo());
            ps.setString(4, jogador.getTime());
            ps.setInt(5, jogador.getId());

            ps.executeUpdate();

        } catch (SQLException ex) {
            logger.log(Level.SEVERE, null, ex);
        }
    }

    public void removerJogador(int id)
    {
        String sql = "DELETE FROM jogador WHERE id=?";

        try (Connection c = new Conexao().conectBd(); PreparedStatement ps = c.prepareStatement(sql);)
        {
            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException ex) {
            logger.log(Level.SEVERE, null, ex);
        }
    }
}
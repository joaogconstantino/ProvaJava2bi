package com.template;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import java.util.ArrayList;

public class BasketController
{
    @FXML private Button btnAdicionar;
    @FXML private Button btnEditar;
    @FXML private Button btnExcluir;
    @FXML private Button btnLimpar;
    
    @FXML private TextField txtId;
    @FXML private TextField txtNome;
    @FXML private TextField txtPosicao;
    @FXML private TextField txtPontosPorJogo;
    @FXML private TextField txtTime;
    
    @FXML private TableView<BasketDTO> tblBasket;
    @FXML private TableColumn<BasketDTO, Integer> colId;
    @FXML private TableColumn<BasketDTO, String> colNome;
    @FXML private TableColumn<BasketDTO, String> colPosicao;
    @FXML private TableColumn<BasketDTO, Double> colPontos;
    @FXML private TableColumn<BasketDTO, String> colTime;

    @FXML
    private void initialize()
    {
        // Vincula as colunas do TableView com os atributos do BasketDTO
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colPosicao.setCellValueFactory(new PropertyValueFactory<>("posicao"));
        colPontos.setCellValueFactory(new PropertyValueFactory<>("pontosPorJogo"));
        colTime.setCellValueFactory(new PropertyValueFactory<>("time"));
        
        carregarJogadores();

        // Listener: preenche o formulário ao clicar em uma linha da tabela
        tblBasket.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                carregarCampos();
            }
        });

        System.out.println("FXML de Basquete carregado com sucesso!");
    }

    @FXML
    private void carregarJogadores(){
       BasketDAO objBasketDAO = new BasketDAO();
       ArrayList<BasketDTO> listaJogadores = objBasketDAO.listarJogadores();
       tblBasket.setItems(FXCollections.observableArrayList(listaJogadores));
    }

    private void carregarCampos(){
        BasketDTO objBasketDTO = tblBasket.getSelectionModel().getSelectedItem();

        if(objBasketDTO != null)
        {
            txtId.setText(String.valueOf(objBasketDTO.getId()));
            txtNome.setText(objBasketDTO.getNome());
            txtPosicao.setText(objBasketDTO.getPosicao());
            txtPontosPorJogo.setText(String.valueOf(objBasketDTO.getPontosPorJogo()));
            txtTime.setText(objBasketDTO.getTime());
        }
    }

    @FXML
    private void handleAdicionar(ActionEvent event)
    {
        String nome = txtNome.getText();
        String posicao = txtPosicao.getText();
        double pontos = Double.parseDouble(txtPontosPorJogo.getText());
        String time = txtTime.getText();

        BasketDTO objBasketDTO = new BasketDTO();
        objBasketDTO.setNome(nome);
        objBasketDTO.setPosicao(posicao);
        objBasketDTO.setPontosPorJogo(pontos);
        objBasketDTO.setTime(time);

        BasketDAO objBasketDAO = new BasketDAO();
        objBasketDAO.cadastrarJogador(objBasketDTO);

        carregarJogadores();
        handleLimpar(event);
    }

    @FXML
    private void handleEditar(ActionEvent event)
    {
        if (txtId.getText().isEmpty()) return; // Proteção caso nenhum ID esteja carregado

        int id = Integer.parseInt(txtId.getText());
        String nome = txtNome.getText();
        String posicao = txtPosicao.getText();
        double pontos = Double.parseDouble(txtPontosPorJogo.getText());
        String time = txtTime.getText();

        BasketDTO objBasketDTO = new BasketDTO();
        objBasketDTO.setId(id);
        objBasketDTO.setNome(nome);
        objBasketDTO.setPosicao(posicao);
        objBasketDTO.setPontosPorJogo(pontos);
        objBasketDTO.setTime(time);

        BasketDAO objBasketDAO = new BasketDAO();
        objBasketDAO.editarJogador(objBasketDTO);

        carregarJogadores();
        handleLimpar(event);
    }

    @FXML
    private void handleLimpar(ActionEvent event)
    {
        txtId.setText("");
        txtNome.setText("");
        txtPosicao.setText("");
        txtPontosPorJogo.setText("");
        txtTime.setText("");
        tblBasket.getSelectionModel().clearSelection();
    }

    @FXML
    private void handleExcluir(ActionEvent event)
    {
        if (txtId.getText().isEmpty()) return;

        int id = Integer.parseInt(txtId.getText());

        BasketDAO objBasketDAO = new BasketDAO();
        objBasketDAO.removerJogador(id);

        carregarJogadores();
        handleLimpar(event);
    }
}
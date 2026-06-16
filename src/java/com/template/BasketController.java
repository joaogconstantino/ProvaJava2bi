package com.template;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.paint.Color;
import java.util.ArrayList;

public class BasketController {

    @FXML private Button btnAdicionar;
    @FXML private Button btnEditar;
    @FXML private Button btnExcluir;
    @FXML private Button btnLimpar;

    @FXML private TextField txtNome;
    @FXML private ComboBox<String> cmbPosicao;
    @FXML private TextField txtPontosPorJogo;
    @FXML private TextField txtTime;

    @FXML private Label lblStatus;
    @FXML private Label lblContador;

    @FXML private TableView<BasketDTO> tblBasket;
    @FXML private TableColumn<BasketDTO, Integer> colId;
    @FXML private TableColumn<BasketDTO, String> colNome;
    @FXML private TableColumn<BasketDTO, String> colPosicao;
    @FXML private TableColumn<BasketDTO, Double> colPontos;
    @FXML private TableColumn<BasketDTO, String> colTime;

    // Guarda temporariamente o id selecionado já que tiramos o campo visual dele
    private int idSelecionado = -1;

    @FXML
    private void initialize() {
        // Configura as opções permitidas na NBA dentro do ComboBox
        cmbPosicao.setItems(FXCollections.observableArrayList(
                "Armador (PG)", "Ala-Armador (SG)", "Ala (SF)", "Ala-Pivô (PF)", "Pivô (C)"
        ));

        // Vincula as tabelas
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colPosicao.setCellValueFactory(new PropertyValueFactory<>("posicao"));
        colPontos.setCellValueFactory(new PropertyValueFactory<>("pontosPorJogo"));
        colTime.setCellValueFactory(new PropertyValueFactory<>("time"));

        carregarJogadores();

        // Monitora cliques na tabela para habilitar/desabilitar botões e carregar os dados
        tblBasket.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                carregarCampos(newValue);
                btnEditar.setDisable(false);
                btnExcluir.setDisable(false);
                btnAdicionar.setDisable(true); // Bloqueia criar um novo enquanto edita
            }
        });

        definirMensagemStatus("Sistema carregado. Pronto para gerenciamento.", Color.web("#2C3E50"));
    }

    private void carregarJogadores() {
        BasketDAO objBasketDAO = new BasketDAO();
        ArrayList<BasketDTO> listaJogadores = objBasketDAO.listarJogadores();
        tblBasket.setItems(FXCollections.observableArrayList(listaJogadores));
        lblContador.setText("Jogadores: " + listaJogadores.size());
    }

    private void carregarCampos(BasketDTO selecionado) {
        idSelecionado = selecionado.getId();
        txtNome.setText(selecionado.getNome());
        cmbPosicao.setValue(selecionado.getPosicao());
        txtPontosPorJogo.setText(String.valueOf(selecionado.getPontosPorJogo()));
        txtTime.setText(selecionado.getTime());
        definirMensagemStatus("Jogador ID " + idSelecionado + " selecionado.", Color.web("#2980b9"));
    }

    @FXML
    private void handleAdicionar(ActionEvent event) {
        if (!validarFormulario()) return;

        try {
            BasketDTO objBasketDTO = new BasketDTO();
            objBasketDTO.setNome(txtNome.getText().trim());
            objBasketDTO.setPosicao(cmbPosicao.getValue());
            objBasketDTO.setPontosPorJogo(Double.parseDouble(txtPontosPorJogo.getText().trim()));
            objBasketDTO.setTime(txtTime.getText().trim());

            BasketDAO objBasketDAO = new BasketDAO();
            objBasketDAO.cadastrarJogador(objBasketDTO);

            carregarJogadores();
            handleLimpar(event);
            definirMensagemStatus("Sucesso: Novo atleta draftado com sucesso!", Color.web("#27ae60"));
        } catch (NumberFormatException e) {
            definirMensagemStatus("Erro: O campo Pontos deve ser um valor numérico válido (ex: 24.5).", Color.web("#c0392b"));
        }
    }

    @FXML
    private void handleEditar(ActionEvent event) {
        if (idSelecionado == -1) return;
        if (!validarFormulario()) return;

        try {
            BasketDTO objBasketDTO = new BasketDTO();
            objBasketDTO.setId(idSelecionado);
            objBasketDTO.setNome(txtNome.getText().trim());
            objBasketDTO.setPosicao(cmbPosicao.getValue());
            objBasketDTO.setPontosPorJogo(Double.parseDouble(txtPontosPorJogo.getText().trim()));
            objBasketDTO.setTime(txtTime.getText().trim());

            BasketDAO objBasketDAO = new BasketDAO();
            objBasketDAO.editarJogador(objBasketDTO);

            carregarJogadores();
            handleLimpar(event);
            definirMensagemStatus("Sucesso: Informações do atleta atualizadas!", Color.web("#27ae60"));
        } catch (NumberFormatException e) {
            definirMensagemStatus("Erro: Pontuação inválida.", Color.web("#c0392b"));
        }
    }

    @FXML
    private void handleExcluir(ActionEvent event) {
        if (idSelecionado == -1) return;

        BasketDAO objBasketDAO = new BasketDAO();
        objBasketDAO.removerJogador(idSelecionado);

        carregarJogadores();
        handleLimpar(event);
        definirMensagemStatus("Sucesso: Atleta dispensado da franquia.", Color.web("#27ae60"));
    }

    @FXML
    private void handleLimpar(ActionEvent event) {
        idSelecionado = -1;
        txtNome.setText("");
        cmbPosicao.setValue(null);
        txtPontosPorJogo.setText("");
        txtTime.setText("");

        tblBasket.getSelectionModel().clearSelection();
        btnEditar.setDisable(true);
        btnExcluir.setDisable(true);
        btnAdicionar.setDisable(false);
        definirMensagemStatus("Formulário limpo.", Color.web("#7f8c8d"));
    }

    private boolean validarFormulario() {
        if (txtNome.getText().trim().isEmpty() ||
                cmbPosicao.getValue() == null ||
                txtPontosPorJogo.getText().trim().isEmpty() ||
                txtTime.getText().trim().isEmpty()) {

            definirMensagemStatus("Erro: Todos os campos marcados com * são obrigatórios!", Color.web("#c0392b"));
            return false;
        }
        return true;
    }

    private void definirMensagemStatus(String texto, Color cor) {
        lblStatus.setText(texto);
        lblStatus.setTextFill(cor);
    }
}
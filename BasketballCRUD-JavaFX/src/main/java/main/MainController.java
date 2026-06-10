package main;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import model.dao.BasketballDAO;
import model.dto.BasketballDTO;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    @FXML private TextField txtId, txtNome, txtTime, txtPosicao, txtPontos;
    @FXML private TableView<BasketballDTO> tblJogadores;
    @FXML private TableColumn<BasketballDTO, Integer> colId;
    @FXML private TableColumn<BasketballDTO, String> colNome, colTime, colPosicao;
    @FXML private TableColumn<BasketballDTO, Double> colPontos;

    private ObservableList<BasketballDTO> listaJogadores;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        carregarJogadores();
    }

    private void carregarJogadores() {
        BasketballDAO dao = new BasketballDAO();
        ArrayList<BasketballDTO> lista = dao.selectBasketball();
        listaJogadores = FXCollections.observableArrayList(lista);

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colTime.setCellValueFactory(new PropertyValueFactory<>("time"));
        colPosicao.setCellValueFactory(new PropertyValueFactory<>("posicao"));
        colPontos.setCellValueFactory(new PropertyValueFactory<>("pontosPorJogo"));

        tblJogadores.setItems(listaJogadores);
    }

    @FXML
    void cadastrarJogador() {
        try {
            BasketballDTO dto = new BasketballDTO();
            dto.setNome(txtNome.getText());
            dto.setTime(txtTime.getText());
            dto.setPosicao(txtPosicao.getText());
            dto.setPontosPorJogo(Double.parseDouble(txtPontos.getText()));

            new BasketballDAO().insertBasketball(dto);
            limparCampos();
            carregarJogadores();
            alert("Sucesso", "Cadastrado!");
        } catch(Exception e){
            alert("Erro", "Dados inválidos!");
        }
    }

    @FXML
    void atualizarJogador() {
        if(txtId.getText().isEmpty()) return;

        BasketballDTO dto = new BasketballDTO();
        dto.setId(Integer.parseInt(txtId.getText()));
        dto.setNome(txtNome.getText());
        dto.setTime(txtTime.getText());
        dto.setPosicao(txtPosicao.getText());
        dto.setPontosPorJogo(Double.parseDouble(txtPontos.getText()));

        new BasketballDAO().updateBasketball(dto);
        limparCampos();
        carregarJogadores();
    }

    @FXML
    void deletarJogador() {
        if(txtId.getText().isEmpty()) return;

        BasketballDTO dto = new BasketballDTO();
        dto.setId(Integer.parseInt(txtId.getText()));

        new BasketballDAO().deleteBasketball(dto);
        limparCampos();
        carregarJogadores();
    }

    @FXML
    void selecionarJogador(MouseEvent e) {
        BasketballDTO s = tblJogadores.getSelectionModel().getSelectedItem();
        if(s != null){
            txtId.setText(String.valueOf(s.getId()));
            txtNome.setText(s.getNome());
            txtTime.setText(s.getTime());
            txtPosicao.setText(s.getPosicao());
            txtPontos.setText(String.valueOf(s.getPontosPorJogo()));
        }
    }

    @FXML
    void limparCampos() {
        txtId.clear(); txtNome.clear(); txtTime.clear(); txtPosicao.clear(); txtPontos.clear();
    }

    private void alert(String t, String m){
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(t);
        a.setContentText(m);
        a.showAndWait();
    }
}

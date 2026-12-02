package br.org.churcherp.churcherpbeta.util;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

public class GeradorAlert {
    /**
     * Mostra a mensagem "Preencha corretamente os campos destacados."
     */
    public static void alertCampoPreenchidoErrado() {
        Alert alert = new Alert(Alert.AlertType.WARNING, "Preencha corretamente os campos destacados.", ButtonType.OK);
        alert.show();
    }

    /**
     * Mostra a mensagem "Ops! Ocorreu um erro interno do sistema!"
     */
    public static void alertErroDeSistema() {
        Alert alert = new Alert(Alert.AlertType.ERROR, "Ops! Ocorreu um erro interno do sistema!", ButtonType.OK);
        alert.show();
    }

    /**
     * Mostra a mensagem "Ops! Ocorreu um erro interno do sistema ao tentar [operacaoFalhou]! [mensagem]."
     * @param operacaoFalhou descrição da ação que gerou o erro.
     * @param mensagem texto que será colocado no final da mensagem de erro.
     */
    public static void alertErroDeSistema(String operacaoFalhou, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.ERROR, "Ops! Ocorreu um erro interno do sistema ao tentar "
                +operacaoFalhou+"!\n"+mensagem, ButtonType.OK);
        alert.show();
    }

    /**
     * Mostra a mensagem "Operação realizada com sucesso!"
     */
    public static void alertSucesso() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, "Operação realizada com sucesso!", ButtonType.OK);
        alert.show();
    }

    /**
     * Mostra a mensagem "Nenhum resultado encontrado!"
     */
    public static void alertSemResultado() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, "Nenhum resultado encontrado!", ButtonType.OK);
        alert.show();
    }

    /**
     * Mostra a mensagem "Excluido com sucesso!"
     */
    public static void alertRemovidoComSucesso() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, "Excluido com sucesso!", ButtonType.OK);
        alert.show();
    }

    /**
     * Mostra a mensagem "Erro ao remover! Tente novamente."
     */
    public static void alertErroAoRemover() {
        Alert alert = new Alert(Alert.AlertType.ERROR, "Erro ao remover! Tente novamente.", ButtonType.OK);
        alert.show();
    }

    /**
     * Mostra a mensagem "Erro ao adicionar! Tente novamente."
     */
    public static void alertErroAoAdicionar() {
        Alert alert = new Alert(Alert.AlertType.ERROR, "Erro ao adicionar! Tente novamente.", ButtonType.OK);
        alert.show();
    }

}

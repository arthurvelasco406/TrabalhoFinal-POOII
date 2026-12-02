package br.org.churcherp.churcherpbeta.controller.template;

import br.org.churcherp.churcherpbeta.Router;
import br.org.churcherp.churcherpbeta.enums.Url;
import br.org.churcherp.churcherpbeta.util.GeradorAlert;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

import java.util.Optional;

public abstract class FormTemplate<T> {

    public void salvar() {
        if (!validarDados()) {
            return;
        }

        Optional<T> o = gerarDto();

        if (o.isEmpty()) {
            return;
        }

        try {
            boolean sucesso = serviceSalvar(o.get());

            if (!sucesso) {
                informarFalha();
                return;
            }

            informarSucesso();
            redirecionarPagina();

        } catch (Exception e) {
            e.printStackTrace();
            informarErroSistema();
        }
    }

    protected abstract boolean validarDados();

    protected abstract Optional<T> gerarDto();

    protected abstract boolean serviceSalvar(T o);

    protected abstract void informarSucesso();

    protected abstract void redirecionarPagina();

    protected abstract void informarFalha();

    protected abstract void informarErroSistema();

    /**
     * Mostra a mensagem de confirmação e caso seja clicado em OK, executa redirecionarPagina().
     * @param mensagemConfirmacao Texto que será mostrado ao usuário para confirmação.
     */
    protected void cancelarOperacao(String mensagemConfirmacao) {
        try {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setContentText(mensagemConfirmacao);
            Optional<ButtonType> result = alert.showAndWait();

            if (result.isPresent() && result.get() == ButtonType.OK) {
                redirecionarPagina();
            }

        } catch (Exception e) {
            e.printStackTrace();
            GeradorAlert.alertErroDeSistema();
        }
    }
}

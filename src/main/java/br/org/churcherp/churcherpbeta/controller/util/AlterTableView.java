package br.org.churcherp.churcherpbeta.controller.util;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableView;

import java.util.Comparator;
import java.util.List;

public class AlterTableView {

    /**
     * @param table Tabela onde os items serão adicionados.
     * @param items Lista de items para serem adicionados na tabela.
     * @param <T>
     * @throws IllegalArgumentException caso algum dos parâmetros seja nulo.
     */
    public static <T> void setTable(TableView<T> table, List<T> items) throws IllegalArgumentException{
        if (table == null || items == null) {
            throw new IllegalArgumentException("Erro ao adicionar elementos de lista em TableView. Parâmetro(s) nulo(s)." +
                    "table = ["+table.toString()+"] " +
                    "list = "+items.toString()+"] ");
        }

        ObservableList<T> obsList = FXCollections.observableArrayList();
        obsList.addAll(items);
        table.setItems(obsList);
    }

    /**
     * @param table Tabela onde os items serão adicionados.
     * @param items Lista de items para serem adicionados na tabela.
     * @param comparator interface Comparator para ordenação dos elementos.
     * @param <T>
     * @throws IllegalArgumentException caso algum dos parâmetros seja nulo.
     */
    public static <T> void setTable(TableView<T> table, List<T> items, Comparator<T> comparator) throws IllegalArgumentException{
        if (table == null || items == null || comparator == null) {
            throw new IllegalArgumentException("Erro ao adicionar elementos de lista em TableView. Parâmetro(s) nulo(s)." +
                    "table = ["+table.toString()+"] " +
                    "list = "+items.toString()+"] "+
                    "comparator = " + comparator.toString());
        }

        ObservableList<T> obsList = FXCollections.observableArrayList();
        obsList.addAll(items);
        obsList.sort(comparator);
        table.setItems(obsList);
    }
}

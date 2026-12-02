package br.org.churcherp.churcherpbeta.util;

import javafx.scene.Node;

import java.util.ArrayList;

public class TrocadorEstilo {

    /**
     * Aplica borda vermelha no elemento.
     */
    public static void putRedBorder(Node element) {
        putStyleOnElement(element, "-fx-border-color: #ff0000");
    }

    /**
     * Aplica borda vermelha nos elementos de um ArrayList usando a função putRedBorder().
     */
    public static void putRedBorderOnElementsList(ArrayList<? extends Node> elements){
        if (elements != null && !elements.isEmpty()){
            for (Node el : elements) {
                putRedBorder(el);
            }
        }
    }

    /**
     * Coloca o estilo padrão de volta no elemento.
     */
    public static void resetStyle(Node element) {
        if (element != null) {
            element.setStyle("");
        }
    }

    public static void resetStyleOnElementsList(ArrayList<? extends Node> elements) {
        if (elements != null && !elements.isEmpty()){
            for (Node el : elements) {
                resetStyle(el);
            }
        }
    }

    public static void putStyleOnElement(Node element, String style){
        if (element != null && style != null && !style.isBlank()){
            element.setStyle(style);
        }
    }

    public static void putStyleOnElementsList(ArrayList<? extends Node> elements, String style){
        if (elements != null && !elements.isEmpty() && style != null && !style.isBlank()){
            for (Node el : elements){
                putStyleOnElement(el, style);
            }
        }
    }

}

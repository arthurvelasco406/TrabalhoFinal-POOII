package br.org.churcherp.churcherpbeta.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

public class ConversorData {

    /**
     * @param data no formato "dd/mm/aaaa"
     */
    public static LocalDate converterData(String data) {
        if (Validador.validarDataString(data)) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
            return LocalDate.parse(data, formatter);
        }
        return null;
    }

    /**
     * @return String no formato "dd/mm/aaaa"
     */
    public static String converterLocalDate(LocalDate data) {
        if (data != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
            return data.format(formatter);
        }
        return null;
    }
}

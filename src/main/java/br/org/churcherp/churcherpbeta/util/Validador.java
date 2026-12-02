package br.org.churcherp.churcherpbeta.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

public class Validador {

    /**
     * @param data no formato "dd/mm/aaaa"
     */
    public static boolean validarDataString(String data) {
        if (data == null || data.isBlank()) {
            return false;
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
        try {
            LocalDate dataFormatada = LocalDate.parse(data, formatter);
            return validarDataLocalDate(dataFormatada);
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean validarDataLocalDate(LocalDate data) {
        if (data == null) {
            return false;
        }

        try {
            return !data.isAfter(LocalDate.now());
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean validarEmail(String email) {
        if (email == null || email.isBlank()) {
            return false;
        }
        return email.matches("^[\\w.%+-]+@[\\w-]+(\\.[\\w-]+)+$");
    }

    /**
     * @param cpf no formato "012.345.678-90"
     */
    public static boolean validarCpf(String cpf) {
        if (cpf == null || cpf.isBlank()) {
            return false;
        }
        return cpf.matches("^\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}$");
    }

    public static boolean validarTelefone(String telefone) {
        if (telefone == null || telefone.isBlank()) {
            return false;
        }
        return telefone.matches("^[0-9()\\-\\s]+$");
    }

    /**
     * Verifica se não existe números ou caracteres especiais no nome.
     */
    public static boolean validarNomePessoa(String nome) {
        return nome.matches("^[a-zA-ZÀ-ÿ\\s']+$");
    }


    /**
     * Verifica se não existe números ou caracteres especiais no nome.
     */
    public static boolean validarNomeMinisterio(String nome) {
        return nome.matches("^[a-zA-ZÀ-ÿ\\s']+$");
    }
}

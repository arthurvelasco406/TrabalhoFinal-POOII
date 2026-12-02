package br.org.churcherp.churcherpbeta.dao;

import java.sql.*;
import java.util.ArrayList;
import br.org.churcherp.churcherpbeta.model.Membro;

public class MembroDAO extends CrudDAO<Membro> {

    private static MembroDAO dao;

    //COLUNAS
    private final static int ID = 1; //Automatizado pelo banco
    private final static int NOME = 2;
    private final static int DATA_NASCIMENTO = 3;
    private final static int SEXO = 4;
    private final static int IS_DIZIMISTA = 5;
    private final static int ESTADO_CIVIL = 6;
    private final static int STATUS = 7;
    private final static int DATA_CADASTRO = 8;
    private final static int DATA_ENTRADA = 9;
    private final static int IS_BATIZADO = 10;
    private final static int DATA_BATISMO = 11;
    private final static int TELEFONE = 12;
    private final static int EMAIL = 13;
    private final static int CPF = 14;
    private final static int FOTO = 15;
    private final static int ENDERECO = 16;
    private final static int OBSERVACOES = 17;
    private final static int CARGO_PRINCIPAL = 18;

    private static final String SQL_FINDALL = "select * from membro;";

    public static MembroDAO getInstance() {
        if (dao == null) {
            dao = new MembroDAO();
        }
        return dao;
    }

    public ArrayList<Membro> findByName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Erro: Parâmetro nome [" + name + "] nulo ou vazio para realizar pesquisa!");
        }

        String sql = "select * from membro where nome like '%" + name + "%';";
        try {
            return super.search(sql);

        } catch (Exception e) {
            throw new RuntimeException("Erro: Falha ao executar query [" + sql + "] no banco de dados.", e);
        }
    }

    @Override
    Class<Membro> getEntityClass() {
        return Membro.class;
    }

}

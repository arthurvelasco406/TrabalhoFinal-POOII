package br.org.churcherp.churcherpbeta.dao;

import java.util.ArrayList;
import br.org.churcherp.churcherpbeta.model.Ministerio;

public class MinisterioDAO extends CrudDAO<Ministerio> {

    private static MinisterioDAO dao;

    public static MinisterioDAO getInstance() {
        if (dao == null) {
            dao = new MinisterioDAO();
        }
        return dao;
    }

    @Override
    Class<Ministerio> getEntityClass() {
        return Ministerio.class;
    }

    public ArrayList<Ministerio> findByNome(String nome) {
        if (nome == null || nome.isEmpty()) {
            throw new IllegalArgumentException("Erro (MembroDAO): Nome nulo ou vazio na pesquisa!");
        }

        String sql = "select * from ministerio where nome like '%" + nome + "%';";

        try {
            return search(sql);

        } catch (Exception e) {
            throw new RuntimeException("Erro: Falha ao executar query [" + sql + "] no banco de dados.", e);
        }
    }

}

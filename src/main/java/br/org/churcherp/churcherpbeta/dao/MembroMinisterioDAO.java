package br.org.churcherp.churcherpbeta.dao;

import br.org.churcherp.churcherpbeta.model.MembroMinisterio;

import java.util.ArrayList;

public class MembroMinisterioDAO extends CrudDAO<MembroMinisterio> {
    private static MembroMinisterioDAO dao;
    private static String TABLE_NAME = "rel_membro_ministerio";
    private static String COLUMN_ID_MEMBRO = "id_membro";
    private static String COLUMN_ID_MINISTERIO = "id_ministerio";

    public static MembroMinisterioDAO getInstance() {
        if (dao == null) {
            dao = new MembroMinisterioDAO();
        }
        return dao;
    }

    @Override
    protected Class<MembroMinisterio> getEntityClass() {
        return MembroMinisterio.class;
    }

    public ArrayList<MembroMinisterio> findByMembroId(Integer idMembro) {
        if (idMembro == null || idMembro < 0) {
            throw new IllegalArgumentException("Erro: Parâmetro id [" + idMembro + "] inválido ou nulo para pesquisar!");
        }

        try {
            return findByFkColumnId(COLUMN_ID_MEMBRO, idMembro);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public ArrayList<MembroMinisterio> findByMinisterioId(Integer idMinisterio) {
        if (idMinisterio == null || idMinisterio < 0) {
            throw new IllegalArgumentException("Erro: Parâmetro id [" + idMinisterio + "] inválido ou nulo para pesquisar!");
        }

        try {
            return findByFkColumnId(COLUMN_ID_MINISTERIO, idMinisterio);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    private ArrayList<MembroMinisterio> findByFkColumnId(String columnName, Integer id) {
        if (columnName.isBlank() || columnName == null) {
            throw new IllegalArgumentException("Erro: Parâmetro nome da coluna [" + columnName + "] inválido ou nulo para pesquisar!");
        }
        if (id == null || id < 0) {
            throw new IllegalArgumentException("Erro: Parâmetro id [" + id + "] inválido ou nulo para pesquisar!");
        }

        String sql = "select * from " + TABLE_NAME + " where " + columnName + " = " + id + ";";

        try {
            return super.search(sql);

        } catch (Exception e) {
            throw new RuntimeException("Erro: Falha ao pesquisar na tabela [" + TABLE_NAME + "] com coluna [" + columnName + " = " + id + "].", e);
        }
    }

    public boolean removeAllByMinisterioId(Integer ministerioId){
        if (ministerioId == null || ministerioId <= 0){
            throw new IllegalArgumentException("Erro: Id de ministerio [" + ministerioId + "] inválido ou nulo para remover relacionamentos com membros!");
        }

        try {
            return removeAllByColumnId(COLUMN_ID_MINISTERIO, ministerioId);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean removeAllByMembroId(Integer membroId){
        if (membroId == null || membroId <= 0){
            throw new IllegalArgumentException("Erro: Id de membro [" + membroId + "] inválido ou nulo para remover relacionamentos com ministerios!");
        }

        try {
            return removeAllByColumnId(COLUMN_ID_MEMBRO, membroId);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private boolean removeAllByColumnId(String column, Integer id) {
        ArrayList<MembroMinisterio> listRemove = findByFkColumnId(column, id);

        for (MembroMinisterio mm : listRemove) {
            boolean removido = super.removeById(mm.getId());
            if (!removido) {
                return false;
            }
        }

        return true;
    }

}

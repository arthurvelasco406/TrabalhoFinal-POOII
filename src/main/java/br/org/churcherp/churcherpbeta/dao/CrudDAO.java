package br.org.churcherp.churcherpbeta.dao;

import br.org.churcherp.churcherpbeta.model.Identificavel;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public abstract class CrudDAO<T extends Identificavel> implements DAO<T>{

    @PersistenceUnit
    protected EntityManagerFactory emf;

    abstract Class<T> getEntityClass();

    @Override
    public boolean add(T o) {
        if (o == null) {
            throw new IllegalArgumentException("Erro: Parâmetro " + o.getClass().getName() + " [" + o + "] não pode ser nulo!");
        }

        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(o);
            em.getTransaction().commit();
            return true;

        } catch (Exception e) {
            throw new RuntimeException("Erro: Falha ao adicionar " + o.getClass().getName() + " [" + o + "] no banco de dados.", e);
        } finally {
            em.close();
        }
    }

    @Override
    public ArrayList<T> findAll() {
        if (getEntityClass() == null) {
            throw new IllegalArgumentException("Erro: Parametro classe nulo.");
        }

        String tableName = getEntityClass().getAnnotation(Table.class).name();
        String sqlQuery = "select * from " + tableName + ";";

        try {
            return search(sqlQuery);

        } catch (Exception e) {
            throw new RuntimeException("Erro: Falha ao executar query [" + sqlQuery + "] no banco de dados.", e);
        }
    }

    @Override
    public Optional<T> findById(Integer id) {
        if (id == null || id < 0) {
            throw new IllegalArgumentException("Erro: Parâmetro id [" + id + "] inválido ou nulo para pesquisar!");
        }

        EntityManager em = emf.createEntityManager();
        try {
            T object = em.find(getEntityClass(), id);
            em.close();
            Optional<T> objectOp = Optional.of(object);

            return objectOp;

        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            em.close();
        }
    }

    @Override
    public boolean update(T o){
        if (o == null) {
            throw new IllegalArgumentException("Erro (MembroDAO): Membro nulo!");
        }
        if (o.getId() <= 0) {
            throw new IllegalArgumentException("Erro (MembroDAO): Id de membro invalido!");
        }

        int id = o.getId();
        if (findById(id).isEmpty()) {
            throw new IllegalArgumentException("Erro (MembroDAO): Id inválido não corresponde a nenhum membro!");
        }

        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();
            em.merge(o);
            return true;

        } catch (RuntimeException rte) {
            em.getTransaction().rollback();
            throw new RuntimeException("Erro (MembroDAO): Falha ao editar membro. Operação cancelada!", rte);
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            em.getTransaction().commit();
            em.close();
        }
    }

    @Override
    public boolean removeById(Integer id){
        if (id == null || id < 0) {
            throw new IllegalArgumentException("Erro: Parâmetro id [" + id + "] inválido ou nulo para remover!");
        }
        if (findById(id).isEmpty()) {
            throw new IllegalArgumentException("Erro: Não existe registro com o id [" + id + "] para a remoção.");
        }

        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            T objectToRemove = em.find(getEntityClass(), id);
            em.remove(objectToRemove);
            return true;

        } catch (RuntimeException rte) {
            em.getTransaction().rollback();
            throw new RuntimeException("Erro: Falha ao remover. Operação cancelada!", rte);
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            em.getTransaction().commit();
            em.close();
        }
    }

    protected ArrayList<T> search(String sql) {
        if (getEntityClass() == null) {
            throw new IllegalArgumentException("Erro: Parametro classe nulo.");
        }
        if (sql == null || sql.isBlank()) {
            throw new IllegalArgumentException("Erro: Parâmetro sql [" + sql + "] não pode ser nulo ou vazio para execução de query.");
        }

        EntityManager em = emf.createEntityManager();
        try {
            List<T> resultList = em.createNativeQuery(sql, getEntityClass()).getResultList();
            return new ArrayList<T>(resultList);

        } catch (Exception e) {
            throw new RuntimeException("Erro: Falha ao executar query [" + sql + "] no banco de dados.", e);
        } finally {
            em.close();
        }
    }

}

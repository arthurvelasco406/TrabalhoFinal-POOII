package br.org.churcherp.churcherpbeta.dao;

import br.org.churcherp.churcherpbeta.model.Identificavel;

import java.util.ArrayList;
import java.util.Optional;

public interface DAO<T extends Identificavel> {

    public boolean add(T o);

    public ArrayList<T> findAll();

    public Optional<T> findById(Integer id);

    public boolean update(T o);

    public boolean removeById(Integer id);
    
}

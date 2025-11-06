package java19.service;

import java19.dao.GenericDao;

import java.util.List;

public interface GenericService<T> extends GenericDao<T> {
    void create(T t);
    List<T> getAll();
    T findById(Long id);
    void update(Long id, T t);
    void delete(Long id);
}

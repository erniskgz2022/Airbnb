package java19.dao;

import java.util.List;

public interface GenericDao <T>{
    void create(T t);
    List<T> getAll();
    T findById(Long id);
    void update(Long id, T t);
    void delete(Long id);
}

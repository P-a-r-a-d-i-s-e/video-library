package com.sololevelingdev.database.dao;

import java.util.List;
import java.util.Optional;

public interface Dao <K, E, C> {

    E save(E entity, C connection);

    List<E> finaAll(C connection);

    Optional<E> findById(K id, C connection);

    void update(E entity, C connection);

    boolean delete(E id, C connection);
}

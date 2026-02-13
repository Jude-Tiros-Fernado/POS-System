package com.devstack.pos.davo;

import java.util.List;

public interface CrudDavo<T,ID> extends SuperDavo {
    public boolean  Save(T t);
    public boolean  update(T t);
    public boolean  delete(ID id);
    public T  findById(ID id);
    public List<T> findAll();
}

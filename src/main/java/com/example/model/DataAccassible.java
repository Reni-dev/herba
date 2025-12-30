package com.example.model;

import java.util.List;

public interface DataAccassible<T> {
    public List<T> get();
    public void add(T data);    
    public void edit(T data, int id);
    public void delete(int id);
}

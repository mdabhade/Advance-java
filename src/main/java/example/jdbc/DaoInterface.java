package example.jdbc;

import java.util.Collection;

public interface DaoInterface<T,Id> {
    Collection<T> retrieveAll();
     T retriveOne(Id id);
     //data insertion
     void create(T t);
     //data update
     void update(T t);
     //data delete
     void delete(Id id);
}
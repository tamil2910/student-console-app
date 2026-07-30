package airtribe.learntrack.service;

import java.util.ArrayList;
import java.util.List;

public class BaseService<T> {
  private final List<T> entityList = new ArrayList<>();
  public BaseService(T entity) {}

  public T addItem(T entity) {
    // Implementation for adding the entity goes here
    entityList.add(entity);
    return entity;
  }

  public T updateItem(int id, T entity) {
    // Implementation for updating the entity goes here
    entityList.set(id, entity);
    return entity;
  }

  public Boolean deleteItem(int id) {
    // Implementation for deleting the entity goes here

    Boolean isContains = entityList.size() > id && id >= 0;

    T removedEntity = isContains ? entityList.remove(id) : null;
    return removedEntity != null ? true : false;
  } 

  public List<T> getAllItems() {
    // Implementation for reading all entities goes here
    return new ArrayList<>(entityList);
  }

  public T getItemById(int id) {
    return entityList.size() > id && id >= 0 ? entityList.get(id) : null;
  }

}

package airtribe.learntrack.service;

import java.util.ArrayList;
import java.util.List;

import airtribe.learntrack.entity.BaseModel;

public class BaseService<T extends BaseModel> {
  private final List<T> entityList = new ArrayList<>();
  public BaseService(T entity) {}

  public T addItem(T entity) {
    // Implementation for adding the entity goes here
    entityList.add(entity);
    return entity;
  }

  public T updateItem(int id, T entity) {
    // Update by business ID instead of list index.
    for (int i = 0; i < entityList.size(); i++) {
      if (entityList.get(i).getId() == id) {
        entityList.set(i, entity);
        return entity;
      }
    }
    return null;
  }

  public Boolean deleteItem(int id) {
    // Delete by business ID instead of list index.
    for (int i = 0; i < entityList.size(); i++) {
      if (entityList.get(i).getId() == id) {
        entityList.remove(i);
        return true;
      }
    }
    return false;
  } 

  public List<T> getAllItems() {
    // Implementation for reading all entities goes here
    return new ArrayList<>(entityList);
  }

  public T getItemById(int id) {
    for (T entity : entityList) {
      if (entity.getId() == id) {
        return entity;
      }
    }
    return null;
  }

}

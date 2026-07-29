package airtribe.learntrack.service;
import java.util.List;

public interface CrudMethodsInterface<T> {
  T create(T payload);
  T update(int id, T payload);
  List<T> readAll();
  T readById(int id);
  Boolean delete(int id);
}

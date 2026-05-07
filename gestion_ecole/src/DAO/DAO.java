package DAO;
import java.util.*;

public interface DAO<T> {
	List <T> getAll();
	T get(int id);
	int insert(T t);
	int update(T t);
	int delete(T t);

	
	


}

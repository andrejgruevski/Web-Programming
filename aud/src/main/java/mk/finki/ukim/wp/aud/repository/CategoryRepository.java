package mk.finki.ukim.wp.aud.repository;

import mk.finki.ukim.wp.aud.model.Category;
import java.util.*;
public interface CategoryRepository {

    Category save (Category category);
    List<Category> findAll();
    Optional<Category> findByName(String name);
    List<Category> search(String text);
    void delete(String name);
}

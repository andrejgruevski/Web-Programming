
package mk.finki.ukim.wp.aud.repository.impl;

import mk.finki.ukim.wp.aud.bootstrap.DataHolder;
import mk.finki.ukim.wp.aud.model.Category;
import mk.finki.ukim.wp.aud.repository.CategoryRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class InMemoryCategoryRepositoryImpl implements CategoryRepository {

    @Override
    public Category save(Category category) {
        DataHolder.categories.removeIf(c ->
                c.getName().equals(category.getName()));

        DataHolder.categories.add(category);
        return category;
    }

    @Override
    public List<Category> findAll() {
        return DataHolder.categories;
    }

    @Override
    public Optional<Category> findByName(String name) {
        return DataHolder.categories.stream()
                .filter(c -> c.getName().equals(name))
                .findFirst();
    }

    @Override
    public List<Category> search(String text) {
        return DataHolder.categories.stream()
                .filter(c -> c.getName().contains(text)
                        || c.getDescription().contains(text))
                .toList();
    }

    @Override
    public void delete(String name) {
        DataHolder.categories.removeIf(c ->
                c.getName().equals(name));
    }
}

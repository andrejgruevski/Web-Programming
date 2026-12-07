package mk.ukim.finki.wp.exam.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import mk.ukim.finki.wp.exam.example.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}

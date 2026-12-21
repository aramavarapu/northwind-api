package com.pluralsight.northwindapi.repository;
import com.pluralsight.northwindapi.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CategoryRepository extends JpaRepository<Category, Integer> {
}

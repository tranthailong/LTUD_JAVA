package vn.edu.gdu.springjpalab.lap4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.gdu.springjpalab.lap4.entity.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
}
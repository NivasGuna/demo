package springpractice.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import springpractice.demo.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {

}

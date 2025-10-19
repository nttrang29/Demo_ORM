package com.example.salon.repository;

import com.example.salon.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByName(String name);
    List<Product> findByCategory(String category);
    List<Product> findByNameContainingIgnoreCase(String keyword);
    List<Product> findByPriceBetween(Double min, Double max);
    List<Product> findByPriceGreaterThanEqual(Double price);
    List<Product> findByNameStartingWith(String prefix);
    List<Product> findByNameEndingWith(String suffix);
    List<Product> findAllByOrderByNameAsc();
    List<Product> findTop5ByOrderByPriceDesc();
    List<Product> findTop3ByOrderByPriceAsc();
    List<Product> findByPriceLessThanEqual(Double price);
    List<Product> findAllByOrderByPriceDesc();
    List<Product> findByNameIsNotNull();
    List<Product> findByCategoryAndInStockTrue(String category);

    @Query("SELECT p FROM Product p WHERE LOWER(p.category) = LOWER(:category)")
    List<Product> findByCategoryIgnoreCase(@Param("category") String category);

    @Query("SELECT p FROM Product p WHERE p.price > :minPrice ORDER BY p.price ASC")
    List<Product> findExpensiveProductsOrdered(@Param("minPrice") Double minPrice);

    @Query(value = "SELECT * FROM products ORDER BY price DESC LIMIT 5", nativeQuery = true)
    List<Product> findTop5ExpensiveProductsNative();

    @Query(value = "SELECT * FROM products WHERE name LIKE %:part%", nativeQuery = true)
    List<Product> findByNamePartNative(@Param("part") String part);

    @Query("SELECT COUNT(p) FROM Product p")
    long countAllProducts();

    long countByPriceGreaterThan(Double price);
}



package com.klu.repository;

import com.klu.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // findBy - basic fetch
    List<Product> findByCategory(String category);
    Product findByName(String name);

    // And / Or
    List<Product> findByCategoryAndPriceGreaterThan(String category, double price);
    List<Product> findByCategoryOrName(String category, String name);

    // Between
    List<Product> findByPriceBetween(double min, double max);

    // Like
    List<Product> findByNameLike(String pattern);

    // GreaterThan
    List<Product> findByPriceGreaterThan(double price);

    // countBy
    long countByCategory(String category);

    // existsBy
    boolean existsByName(String name);

    // deleteBy - @Transactional is mandatory
    @Transactional
    void deleteByName(String name);

    // Custom JPQL query
    @Query("SELECT p FROM Product p ORDER BY p.price ASC")
    List<Product> sortByPrice();
}
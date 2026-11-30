package com.cravekart.repository;

import com.cravekart.entity.Store;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StoreRepository extends JpaRepository<Store, Long> {

    @Query("SELECT s FROM Store s WHERE " +
           "(:search IS NULL OR LOWER(s.name) LIKE LOWER(CONCAT('%', :search, '%')) " +
           " OR LOWER(s.description) LIKE LOWER(CONCAT('%', :search, '%'))) " +
           "AND (:cuisine IS NULL OR LOWER(s.cuisine) = LOWER(:cuisine))")
    List<Store> search(String search, String cuisine);

    @Query("SELECT DISTINCT s.cuisine FROM Store s ORDER BY s.cuisine")
    List<String> findAllCuisines();
}

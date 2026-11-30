package com.cravekart.repository;

import com.cravekart.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
    List<MenuItem> findByStoreIdOrderByCategoryAscNameAsc(Long storeId);
    List<MenuItem> findByStoreIdAndAvailableTrue(Long storeId);
}

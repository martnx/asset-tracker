package com.example.asset_tracker;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AssetRepository extends JpaRepository<Asset, Long> {
    // Spring Data JPA automatically generates the SQL for these method names!
    List<Asset> findByNameContainingIgnoreCase(String name);
    List<Asset> findByCategory(String category);
}
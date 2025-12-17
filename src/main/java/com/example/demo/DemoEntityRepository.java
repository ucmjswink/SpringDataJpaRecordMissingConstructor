package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface DemoEntityRepository extends JpaRepository<DemoEntity, Long> {
    @Query("select de.field from DemoEntity de where de.id=:id")
    Set<DemoField> getDemoFields(@Param("id") Long id);
}

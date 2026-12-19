package org.cr.rental_service.repository;

import org.cr.rental_service.models.entity.Car;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.nio.channels.FileChannel;

public interface CarRepository extends JpaRepository<Car, Long> {

    @Query("""
        SELECT c FROM Car c
                WHERE
                    LOWER(c.brand) LIKE LOWER(CONCAT('%', :phrase, '%'))
                    OR LOWER(c.model) LIKE LOWER(CONCAT('%', :phrase, '%'))
                    OR LOWER(c.price) LIKE LOWER(CONCAT('%', :phrase, '%'))
        """)
    Page<Car> findByPhrase(@Param("phrase") String phrase, Pageable pageable);
}

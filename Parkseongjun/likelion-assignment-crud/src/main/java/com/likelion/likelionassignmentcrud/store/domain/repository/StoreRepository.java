package com.likelion.likelionassignmentcrud.store.domain.repository;

import com.likelion.likelionassignmentcrud.store.domain.Store;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StoreRepository extends JpaRepository<Store, Long> {
    List<Store> findByName(String name);
}

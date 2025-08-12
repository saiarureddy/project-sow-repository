package com.resourcemanagement.project_sow_service.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.resourcemanagement.project_sow_service.entity.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {
    Optional<Client> findByName(String name);

    boolean existsByCode(String code);
}

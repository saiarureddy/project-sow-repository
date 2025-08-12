package com.resourcemanagement.project_sow_service.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.resourcemanagement.project_sow_service.entity.Practice;

public interface PracticeRepository extends JpaRepository<Practice, Long> {

    Practice findByName(String name);
}

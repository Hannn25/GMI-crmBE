package com.gmi.crm.repository;

import com.gmi.crm.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    // Nanti kita bisa tambah custom query di sini, misalnya:
    // List<Project> findBySalesName(String salesName);
}
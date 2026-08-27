package com.gmi.crm.controller;

import com.gmi.crm.dto.ProjectRequestDTO;
import com.gmi.crm.entity.Project;
import com.gmi.crm.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/projects")
@CrossOrigin(origins = "http://localhost:5173") // Sesuaikan sama port React/Vite lu
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    // Endpoint buat narik semua data ke Dashboard & Tabel
    @GetMapping
    public ResponseEntity<List<Project>> getAllProjects() {
        return ResponseEntity.ok(projectService.getAllProjects());
    }

    // Endpoint buat Save (Submit dari Form / Edit)
    @PostMapping
    public ResponseEntity<Project> saveProject(@RequestBody ProjectRequestDTO dto) {
        Project savedProject = projectService.saveOrUpdateProject(dto);
        return ResponseEntity.ok(savedProject);
    }

    // Endpoint buat Delete Project berdasarkan ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id) {
        boolean deleted = projectService.deleteProject(id);
        if (deleted) {
            return ResponseEntity.noContent().build(); // HTTP 204 No Content
        } else {
            return ResponseEntity.notFound().build(); // HTTP 404 Not Found
        }
    }
}
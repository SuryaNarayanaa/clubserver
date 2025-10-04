package in.ac.psgtech.theeye.clubserver.controller;

import in.ac.psgtech.theeye.clubserver.model.Project;
import in.ac.psgtech.theeye.clubserver.model.Member;
import in.ac.psgtech.theeye.clubserver.service.ProjectService;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    // -------------------- CRUD --------------------

    @GetMapping
    public List<Project> getAllProjects() {
        return projectService.getAllProjects();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Project> getProjectById(@PathVariable String id) {
        return projectService.getProjectById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Project createProject(@RequestBody Project project) {
        return projectService.createProject(project);
    }

    @PutMapping("/{id}")
    public Project updateProject(@PathVariable String id, @RequestBody Project project) {
        return projectService.updateProject(id, project);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable String id) {
        projectService.deleteProject(id);
        return ResponseEntity.noContent().build();
    }

    // -------------------- SEARCH / FILTER --------------------

    @GetMapping("/search/by-status")
    public List<Project> getProjectsByStatus(@RequestParam String status) {
        return projectService.getProjectsByStatus(status);
    }

    @GetMapping("/search/by-tag")
    public List<Project> getProjectsByTag(@RequestParam String tag) {
        return projectService.getProjectsByTag(tag);
    }

    @GetMapping("/search/by-member/{memberId}")
    public List<Project> getProjectsByMember(@PathVariable String memberId) {
        Member member = new Member();
        member.setId(memberId); // Only set ID for query
        return projectService.getProjectsByMemberId(memberId);
    }

    @GetMapping("/search/by-name")
    public List<Project> searchProjectsByName(@RequestParam String name) {
        return projectService.searchProjectsByName(name);
    }

    @GetMapping("/search/by-date")
    public List<Project> getProjectsByDateRange(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date start,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date end) {
        return projectService.getProjectsByCreationDateRange(start, end);
    }

    @GetMapping("/search/sorted/points")
    public List<Project> getProjectsSortedByPoints() {
        return projectService.getProjectsSortedByPoints();
    }

    @GetMapping("/search/sorted/updatedAt")
    public List<Project> getProjectsSortedByUpdatedAt() {
        return projectService.getProjectsSortedByUpdatedAt();
    }
}
